package simulation.model;

/**
 * Chaque case contient une cellule tissulaire fixe.
 * La cellule conserve son état. Dans le prototype, elle passe de l’état sain à l’état infecté.
 * Seule une cellule saine peut être infectée. L’état CLEARED est prévu pour le module immunitaire.
 */
public final class TissueCell {
    /** États possibles d’une cellule tissulaire. */
    public enum State {
        /** Cellule saine. */
        HEALTHY,
        /** Cellule infectée. */
        INFECTED,
        /** Case nettoyée par un macrophage. */
        CLEARED
    }

    private State state;

    public TissueCell(State state) {
        this.state = state;
    }

    public State getState() {
        return state;
    }

    public boolean isHealthy() {
        return state == State.HEALTHY;
    }

    public boolean isInfected() {
        return state == State.INFECTED;
    }

    /** Seule la première attaque réussie change l’état de la cellule. */
    public boolean infect() {
        if (!isHealthy()) {
            return false;
        }
        state = State.INFECTED;
        return true;
    }

    public void clear() {
        if (isInfected()) {
            state = State.CLEARED;
        }
    }
}
