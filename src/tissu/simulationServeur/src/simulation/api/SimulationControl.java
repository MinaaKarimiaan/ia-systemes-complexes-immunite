package simulation.api;

/**
 * Cette interface expose les quatre opérations utilisées par le serveur HTTP.
 * Le serveur peut introduire des particules, avancer d’un tour, réinitialiser la grille et lire son état.
 */
public interface SimulationControl {
    void infect();

    void step();

    void reset();

    SimulationSnapshot snapshot();
}
