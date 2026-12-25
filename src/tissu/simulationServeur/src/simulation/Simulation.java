package simulation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import simulation.api.SimulationControl;
import simulation.api.SimulationSnapshot;
import simulation.api.SimulationSnapshot.Position;
import simulation.model.Grid;
import simulation.model.Inflammation;
import simulation.model.TissueCell;
import simulation.model.VirusParticle;

/**
 * Le moteur de simulation conserve la grille du tissu, la liste des particules virales et le numéro du tour.
 * Il initialise la grille, introduit les particules, fait avancer la simulation et fournit un instantané à l’interface.
 */
public final class Simulation implements SimulationControl {
    private final Random random;
    private final Grid<TissueCell> tissue = new Grid<>();
    private final List<VirusParticle> viruses = new ArrayList<>();
    private Inflammation inflammation;
    private int turn;

    public Simulation() {
        this(new Random());
    }

    Simulation(Random random) {
        this.random = random;
        reset();
    }

    /** Réinitialise la grille avec une cellule saine par case. */
    @Override
    public void reset() {
        turn = 0;
        viruses.clear();
        inflammation = new Inflammation(tissue.getWidth(), tissue.getHeight());
        for (int y = 0; y < tissue.getHeight(); y++) {
            for (int x = 0; x < tissue.getWidth(); x++) {
                tissue.set(x, y, new TissueCell(TissueCell.State.HEALTHY));
            }
        }
    }

    private int waveSize() {
        return Math.round(tissue.getWidth() * 0.30f);
    }

    /** Ajoute une particule par case sur un segment continu de la dernière ligne, sans réinitialiser la grille. */
    @Override
    public void infect() {
        int width = tissue.getWidth();
        int length = waveSize();
        int start = random.nextInt(width - length + 1);
        int bottom = tissue.getHeight() - 1;
        for (int x = start; x < start + length; x++) {
            viruses.add(new VirusParticle(x, bottom));
        }
    }

    /** Le moteur applique les pertes dues à l’inflammation après le choix des actions et avant les attaques. */
    @Override
    public void step() {
        turn++;
        for (VirusParticle virus : viruses) {
            virus.chooseAction(tissue, random);
        }

        List<Position> healthy = positions(TissueCell.State.HEALTHY);
        for (Position loss : inflammation.newLosses(buildSignal(), healthy)) {
            tissue.get(loss.x(), loss.y()).destroyByInflammation();
        }

        List<VirusParticle> newborns = new ArrayList<>();
        for (VirusParticle virus : viruses) {
            VirusParticle child = virus.tryInfect(tissue);
            if (child != null) {
                newborns.add(child);
            }
        }
        // Les nouvelles particules rejoignent la liste après le parcours et agissent au tour suivant.
        viruses.addAll(newborns);
    }

    /** Règle provisoire du signal. Chaque cellule infectée ajoute 5 points à chacune de ses voisines orthogonales. */
    private int[][] buildSignal() {
        int width = tissue.getWidth();
        int height = tissue.getHeight();
        int[][] signal = new int[height][width];
        for (Position cell : positions(TissueCell.State.INFECTED)) {
            int x = cell.x();
            int y = cell.y();
            if (x > 0) signal[y][x - 1] += 5;
            if (x < width - 1) signal[y][x + 1] += 5;
            if (y > 0) signal[y - 1][x] += 5;
            if (y < height - 1) signal[y + 1][x] += 5;
        }
        return signal;
    }

    private List<Position> positions(TissueCell.State state) {
        List<Position> cells = new ArrayList<>();
        for (int y = 0; y < tissue.getHeight(); y++) {
            for (int x = 0; x < tissue.getWidth(); x++) {
                if (tissue.get(x, y).getState() == state) {
                    cells.add(new Position(x, y));
                }
            }
        }
        return cells;
    }

    /** Copie les positions des cellules et des particules pour afficher l’état de la grille. */
    @Override
    public SimulationSnapshot snapshot() {
        List<Position> virusPositions = viruses.stream()
                .map(virus -> new Position(virus.getX(), virus.getY()))
                .toList();

        return new SimulationSnapshot(tissue.getWidth(), tissue.getHeight(), turn, waveSize(), false,
                positions(TissueCell.State.INFECTED), positions(TissueCell.State.DESTROYED),
                positions(TissueCell.State.CLEARED), List.of(), virusPositions, List.of(), List.of());
    }

    public Grid<TissueCell> getTissue() {
        return tissue;
    }

    public List<VirusParticle> getViruses() {
        return Collections.unmodifiableList(viruses);
    }

    public int getTurn() {
        return turn;
    }

    public int getHealthyCount() {
        return countCells(TissueCell.State.HEALTHY);
    }

    public int getInfectedCount() {
        return countCells(TissueCell.State.INFECTED);
    }

    private int countCells(TissueCell.State state) {
        int count = 0;
        for (int y = 0; y < tissue.getHeight(); y++) {
            for (int x = 0; x < tissue.getWidth(); x++) {
                if (tissue.get(x, y).getState() == state) {
                    count++;
                }
            }
        }
        return count;
    }
}
