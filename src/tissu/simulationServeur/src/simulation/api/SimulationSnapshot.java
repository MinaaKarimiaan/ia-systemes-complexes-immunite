package simulation.api;

import java.util.List;

/**
 * Cet instantané décrit la grille à un tour donné pour le dessin et les statistiques.
 * Il contient les dimensions, le numéro du tour et les positions des entités. Plusieurs entités peuvent partager une case.
 * Il permet de compter les cellules saines et de déterminer si la simulation peut continuer.
 */
public record SimulationSnapshot(
        int width, int height, int turn, int waveSize, boolean immuneEnabled,
        List<Position> infected, List<Position> destroyed, List<Position> cleared, List<Position> protectedTiles,
        List<Position> viruses, List<Position> bCells, List<Position> macrophages) {

    /** Coordonnées d’une case. */
    public record Position(int x, int y) {}

    /** État de la simulation. La pause suspend uniquement le défilement des tours. */
    public enum Phase { READY, ACTIVE, CLEANING, CLEARED, EXHAUSTED }

    public SimulationSnapshot {
        infected = List.copyOf(infected);
        destroyed = List.copyOf(destroyed);
        cleared = List.copyOf(cleared);
        protectedTiles = List.copyOf(protectedTiles);
        viruses = List.copyOf(viruses);
        bCells = List.copyOf(bCells);
        macrophages = List.copyOf(macrophages);
    }

    public int healthyCount() {
        return width * height - infected.size() - destroyed.size() - cleared.size();
    }

    public Phase phase() {
        if (healthyCount() == 0) {
            return Phase.EXHAUSTED;
        }
        if (!viruses.isEmpty()) {
            return Phase.ACTIVE;
        }
        if (!infected.isEmpty()) {
            return Phase.CLEANING;
        }
        return turn == 0 ? Phase.READY : Phase.CLEARED;
    }

    public boolean canAdvance() {
        return phase() == Phase.ACTIVE || phase() == Phase.CLEANING;
    }
}
