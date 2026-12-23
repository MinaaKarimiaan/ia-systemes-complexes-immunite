"""Champ de signaux fictifs. Lancer ce fichier pour le deuxième exercice."""


def voisins(position, grille):
    """Cases accessibles en haut, en bas, à gauche et à droite, sans diagonales."""
    i, j = position
    hauteur, largeur = len(grille), len(grille[0])
    if not (0 <= i < hauteur and 0 <= j < largeur):
        raise ValueError("La position doit être dans la grille.")

    candidats = [(i - 1, j), (i + 1, j), (i, j - 1), (i, j + 1)]
    return [(x, y) for x, y in candidats if 0 <= x < hauteur and 0 <= y < largeur]


def actualiser_signal(grille, emissions, diffusion=0.4, dissipation=0.1):
    """Ajoute les émissions, diffuse puis atténue le signal sans modifier l’entrée.

    Les émissions associent une quantité à chaque position source.
    Exemple : {(1, 1): 10} ajoute 10 unités au centre d’une grille 3 × 3.
    """
    if not (0 <= diffusion <= 1 and 0 <= dissipation <= 1):
        raise ValueError("Les deux fractions doivent être comprises entre 0 et 1.")
    if not grille or not grille[0] or any(len(l) != len(grille[0]) for l in grille):
        raise ValueError("Il faut une grille rectangulaire non vide.")

    for i, j in emissions:
        if not (0 <= i < len(grille) and 0 <= j < len(grille[0])):
            raise ValueError("La source du signal est en dehors de la grille.")

    # Deux cartes distinctes empêchent le signal de traverser deux cases en un tour.
    suivant = [[0.0 for _ in ligne] for ligne in grille]
    for i, ligne in enumerate(grille):
        for j, niveau in enumerate(ligne):
            ajout = emissions.get((i, j), 0)
            if niveau < 0 or ajout < 0:
                raise ValueError("Les niveaux de signal et les émissions sont positifs ou nuls.")
            total = niveau + ajout
            cases = voisins((i, j), grille)
            part = total * diffusion / 4
            # Au bord, la part d’une direction inaccessible reste sur place.
            suivant[i][j] += total - len(cases) * part
            for x, y in cases:
                suivant[x][y] += part

    return [[niveau * (1 - dissipation) for niveau in ligne] for ligne in suivant]


if __name__ == "__main__":
    # Une seule alerte au premier tour. Les tours suivants n’ajoutent rien.
    carte = [[0, 0, 0], [0, 0, 0], [0, 0, 0]]
    for tour in range(1, 4):
        sources = {(1, 1): 10} if tour == 1 else {}
        carte = actualiser_signal(carte, sources)
        print(f"Tour {tour}   Signal total = {sum(map(sum, carte)):.2f}")
        for ligne in carte:
            print("  ".join(f"{niveau:.2f}" for niveau in ligne))
        print()
