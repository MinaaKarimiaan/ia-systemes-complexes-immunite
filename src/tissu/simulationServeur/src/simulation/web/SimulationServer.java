package simulation.web;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.StringJoiner;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import simulation.Simulation;
import simulation.api.SimulationControl;
import simulation.api.SimulationSnapshot;
import simulation.api.SimulationSnapshot.Position;

/**
 * Ce serveur local reçoit les requêtes HTTP du navigateur.
 * Il transmet chaque commande au moteur et renvoie le dernier instantané au format JSON.
 * Si un répertoire web est indiqué au démarrage, il sert aussi les fichiers HTML, CSS et JavaScript.
 */
public final class SimulationServer {
    private final SimulationControl simulation;
    private final Path webRoot;
    private SimulationSnapshot state;

    public static void main(String[] args) throws IOException {
        int port = args.length == 0 ? 8080 : Integer.parseInt(args[0]);
        Path webRoot = args.length > 1 ? Path.of(args[1]) : null;
        new SimulationServer(new Simulation(), webRoot).start(port);
    }

    public SimulationServer(SimulationControl simulation, Path webRoot) {
        this.simulation = simulation;
        this.webRoot = webRoot;
        state = simulation.snapshot();
    }

    public void start(int port) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", port), 0);
        server.createContext("/", this::handle);
        // Le serveur traite les requêtes dans l’ordre pour associer chaque commande à son instantané.
        server.start();
        String path = webRoot == null ? "/api/state" : "/";
        System.out.println("免疫棋盘已启动，请打开 http://127.0.0.1:" + server.getAddress().getPort() + path);
    }

    private void handle(HttpExchange exchange) throws IOException {
        try (exchange) {
            String path = exchange.getRequestURI().getPath();
            switch (path) {
                case "/", "/index.html" -> serveFile(exchange, "index.html", "text/html");
                case "/style.css" -> serveFile(exchange, "style.css", "text/css");
                case "/app.js", "/board.js" -> serveFile(exchange, path.substring(1), "text/javascript");
                case "/api/state", "/api/step", "/api/infect", "/api/reset" -> handleApi(exchange, path);
                default -> exchange.sendResponseHeaders(404, -1);
            }
        }
    }

    private void serveFile(HttpExchange exchange, String name, String type) throws IOException {
        if (webRoot == null || !Files.isRegularFile(webRoot.resolve(name))) {
            exchange.sendResponseHeaders(404, -1);
            return;
        }
        if (!requireMethod(exchange, "GET")) {
            return;
        }
        // Chaque actualisation relit les fichiers du répertoire web.
        send(exchange, type, Files.readAllBytes(webRoot.resolve(name)));
    }

    private void handleApi(HttpExchange exchange, String path) throws IOException {
        if (!requireMethod(exchange, path.equals("/api/state") ? "GET" : "POST")) {
            return;
        }
        if (path.equals("/api/step") && !state.canAdvance()) {
            exchange.sendResponseHeaders(409, -1);
            return;
        }
        if (path.equals("/api/infect") && state.phase() == SimulationSnapshot.Phase.EXHAUSTED) {
            exchange.sendResponseHeaders(409, -1);
            return;
        }
        switch (path) {
            case "/api/infect" -> simulation.infect();
            case "/api/step" -> simulation.step();
            case "/api/reset" -> simulation.reset();
        }
        if (!path.equals("/api/state")) {
            state = simulation.snapshot();
        }
        send(exchange, "application/json", toJson(state).getBytes(StandardCharsets.UTF_8));
    }

    private static boolean requireMethod(HttpExchange exchange, String method) throws IOException {
        if (method.equals(exchange.getRequestMethod())) {
            return true;
        }
        exchange.getResponseHeaders().set("Allow", method);
        exchange.sendResponseHeaders(405, -1);
        return false;
    }

    private static void send(HttpExchange exchange, String type, byte[] data) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", type + "; charset=utf-8");
        exchange.getResponseHeaders().set("Cache-Control", "no-store");
        exchange.sendResponseHeaders(200, data.length);
        exchange.getResponseBody().write(data);
    }

    /** Chaque position est un couple [x, y]. Plusieurs entités sur la même case conservent chacune leur position. */
    private static String toJson(SimulationSnapshot s) {
        return "{\"width\":" + s.width()
                + ",\"height\":" + s.height()
                + ",\"turn\":" + s.turn()
                + ",\"waveSize\":" + s.waveSize()
                + ",\"immuneEnabled\":" + s.immuneEnabled()
                + ",\"phase\":\"" + s.phase() + "\""
                + ",\"canAdvance\":" + s.canAdvance()
                + ",\"healthyCount\":" + s.healthyCount()
                + ",\"infected\":" + positions(s.infected())
                + ",\"destroyed\":" + positions(s.destroyed())
                + ",\"cleared\":" + positions(s.cleared())
                + ",\"protectedTiles\":" + positions(s.protectedTiles())
                + ",\"viruses\":" + positions(s.viruses())
                + ",\"bCells\":" + positions(s.bCells())
                + ",\"macrophages\":" + positions(s.macrophages()) + "}";
    }

    private static String positions(List<Position> positions) {
        StringJoiner result = new StringJoiner(",", "[", "]");
        for (Position p : positions) {
            result.add("[" + p.x() + "," + p.y() + "]");
        }
        return result.toString();
    }
}
