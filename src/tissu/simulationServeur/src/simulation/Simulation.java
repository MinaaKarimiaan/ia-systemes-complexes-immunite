package simulation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import simulation.api.SimulationControl;
import simulation.api.SimulationSnapshot;
import simulation.api.SimulationSnapshot.Position;
import simulation.model.Grid;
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

    /** Chaque particule choisit son action avant la résolution des attaques. */
    @Override
    public void step() {
        turn++;
        for (VirusParticle virus : viruses) {
            virus.chooseAction(tissue, random);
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

    /** Copie les coordonnées des cases infectées et des particules pour l’affichage. */
    @Override
    public SimulationSnapshot snapshot() {
        List<Position> infected = new ArrayList<>();
        for (int y = 0; y < tissue.getHeight(); y++) {
            for (int x = 0; x < tissue.getWidth(); x++) {
                if (tissue.get(x, y).isInfected()) {
                    infected.add(new Position(x, y));
                }
            }
        }
        List<Position> virusPositions = viruses.stream()
                .map(virus -> new Position(virus.getX(), virus.getY()))
                .toList();

        // Les listes des agents immunitaires et des zones protégées restent vides dans ce prototype.
        return new SimulationSnapshot(tissue.getWidth(), tissue.getHeight(), turn, waveSize(), false,
                infected, List.of(), List.of(), virusPositions, List.of(), List.of());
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
