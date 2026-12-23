"""Exercice 1. Dans VS Code, ouvre ce fichier et clique sur Run Python File."""

from random import Random

from src.innee.macrophage import Macrophage


# Essaie 7 à la place de 3. Dans quelle direction ira le macrophage ?
SIGNAL_BAS = 3
PROBA_GUIDAGE = 1.0  # 1.0 = toujours guidé si possible, 0.0 = patrouille


def afficher(grille, position):
    """Chaque nombre est un niveau de signal. M indique la position de l’agent."""
    for ligne, valeurs in enumerate(grille):
        cases = []
        for colonne, valeur in enumerate(valeurs):
            marque = "M" if (ligne, colonne) == position else " "
            cases.append(f"{marque}{valeur:>2}")
        print(" | ".join(cases))


def main():
    # 1. Ziyang fournira la grille du tissu. Ici, on utilise un exemple fixe.
    signaux = [
        [0, 1, 0],
        [1, 2, 5],
        [0, SIGNAL_BAS, 1],
    ]
    particules = [(1, 2)]  # une particule libre à droite du centre
    debris = []
    hasard = Random(42)  # même graine pour pouvoir rejouer le tour

    # 2. Les coordonnées sont (ligne, colonne) et commencent à zéro.
    agent = Macrophage((1, 1))
    print("Départ", agent.position)
    afficher(signaux, agent.position)

    # 3. La décision utilise les signaux, sans connaître la liste des cibles.
    agent.se_deplacer(signaux, hasard, PROBA_GUIDAGE)
    print("\nArrivée", agent.position)
    afficher(signaux, agent.position)

    # 4. Le macrophage ne peut retirer qu’un objet sur sa case d’arrivée.
    objet = agent.phagocyter(particules, debris)
    print("\nObjet retiré :", objet or "aucun")
    print("Particules libres restantes :", len(particules))


if __name__ == "__main__":
    main()
