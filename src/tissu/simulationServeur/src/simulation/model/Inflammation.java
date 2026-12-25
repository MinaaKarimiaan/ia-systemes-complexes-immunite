package simulation.model;

import java.util.ArrayList;
import java.util.List;

import simulation.api.SimulationSnapshot.Position;

/** Compte, pour chaque cellule saine, les tours consécutifs où le signal atteint ou dépasse le seuil. */
public final class Inflammation {
    private static final int THRESHOLD = 5;
    private static final int REQUIRED_TURNS = 3;
    private final int[][] highTurns;

    public Inflammation(int width, int height) {
        highTurns = new int[height][width];
    }

    /** Renvoie les positions des cellules détruites par l’inflammation au cours de ce tour. */
    public List<Position> newLosses(int[][] signal, List<Position> healthy) {
        List<Position> losses = new ArrayList<>();
        for (Position cell : healthy) {
            int x = cell.x();
            int y = cell.y();
            highTurns[y][x] = signal[y][x] >= THRESHOLD ? highTurns[y][x] + 1 : 0;
            if (highTurns[y][x] == REQUIRED_TURNS) {
                losses.add(cell);
            }
        }
        return losses;
    }
}
