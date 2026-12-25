package simulation.model;

/**
 * La grille conserve le contenu de chaque case. Elle mesure 100 × 100 cases par défaut.
 * Les coordonnées commencent à zéro. L’axe x indique la colonne et l’axe y la ligne.
 * La grille permet de vérifier les limites, de lire une case et d’en modifier le contenu.
 */
public final class Grid<T> {
    private static final int DEFAULT_SIZE = 100;

    private final int width;
    private final int height;
    private final Object[][] cells;

    public Grid() {
        this(DEFAULT_SIZE, DEFAULT_SIZE);
    }

    public Grid(int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Les dimensions de la grille doivent être strictement positives.");
        }

        this.width = width;
        this.height = height;
        this.cells = new Object[height][width];
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public boolean isInBounds(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }

    /** Renvoie le contenu de la case (x, y) ou {@code null} si elle est vide. */
    @SuppressWarnings("unchecked")
    public T get(int x, int y) {
        // La méthode set accepte uniquement des valeurs de type T.
        return (T) cells[y][x];
    }

    /** Écrit une valeur dans la case (x, y). La valeur {@code null} vide la case. */
    public void set(int x, int y, T value) {
        cells[y][x] = value;
    }
}
