package simulation.model;

import java.util.Random;

/**
 * Une particule virale mobile mémorise ses coordonnées et son choix d’attaquer pendant le tour.
 * Sur une cellule saine, elle a une chance sur 30 d’attaquer sur place. Sinon, elle se déplace au hasard.
 * Une infection réussie ajoute une particule sur la même case et conserve la particule initiale.
 * La nouvelle particule agit à partir du tour suivant.
 */
public final class VirusParticle {
    private static final int ATTACK_ODDS = 30;
    private int x;
    private int y;
    private boolean attacking;

    public VirusParticle(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void moveTo(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /** Choisit entre une attaque sur place et un déplacement aléatoire. */
    public void chooseAction(Grid<TissueCell> tissue, Random random) {
        TissueCell target = tissue.get(x, y);
        attacking = target.isHealthy() && random.nextInt(ATTACK_ODDS) == 0;
        if (!attacking) {
            moveRandomly(tissue, random);
        }
    }

    /** Tente un pas dans l’une des quatre directions. La particule reste sur place si elle sortirait de la grille. */
    private void moveRandomly(Grid<TissueCell> tissue, Random random) {
        int nextX = x;
        int nextY = y;
        switch (random.nextInt(4)) {
            case 0 -> nextX++;
            case 1 -> nextX--;
            case 2 -> nextY++;
            case 3 -> nextY--;
        }
        if (tissue.isInBounds(nextX, nextY)) {
            moveTo(nextX, nextY);
        }
    }

    /** Résout l’attaque du tour et renvoie une nouvelle particule en cas de réussite. */
    public VirusParticle tryInfect(Grid<TissueCell> tissue) {
        if (!attacking) {
            return null;
        }
        attacking = false;
        if (tissue.get(x, y).infect()) {
            return new VirusParticle(x, y);
        }
        return null;
    }
}
