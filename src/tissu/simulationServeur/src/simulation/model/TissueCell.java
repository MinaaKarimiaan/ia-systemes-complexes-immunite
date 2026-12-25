package simulation.model;

/**
 * Chaque case contient une cellule tissulaire fixe.
 * Une cellule saine peut être infectée ou mourir à cause de l’inflammation. Un macrophage peut éliminer une cellule infectée.
 */
public final class TissueCell {
    /** États possibles d’une cellule tissulaire. */
    public enum State {
        /** Cellule saine. */
        HEALTHY,
        /** Cellule infectée. */
        INFECTED,
        /** Cellule saine détruite par l’inflammation. */
        DESTROYED,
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

    /** Si plusieurs particules attaquent la même case, seule la première infection réussit. */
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

    public void destroyByInflammation() {
        if (isHealthy()) {
            state = State.DESTROYED;
        }
    }
}
