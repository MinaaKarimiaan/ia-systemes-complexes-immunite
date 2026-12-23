"""Un macrophage perçoit le signal local, se déplace, puis nettoie sa case."""

from .signaux import voisins


class Macrophage:
    def __init__(self, position):
        self.position = position  # (ligne, colonne)

    def se_deplacer(self, signaux, hasard, p_guidage=1.0):
        """Avance d’une case au maximum. Le générateur aléatoire vient du moteur."""
        if not 0 <= p_guidage <= 1:
            raise ValueError("La probabilité de guidage doit être comprise entre 0 et 1.")

        cases = voisins(self.position, signaux)
        if not cases:  # grille réduite à une seule case
            return

        ligne, colonne = self.position
        niveau_ici = signaux[ligne][colonne]
        maximum = max(signaux[i][j] for i, j in cases)

        if max(niveau_ici, maximum) == 0 or hasard.random() >= p_guidage:
            # Aucun signal local ou guidage inactif pendant ce tour.
            self.position = hasard.choice(cases)
        elif maximum > niveau_ici:
            # En cas d’égalité, choisir parmi les meilleures cases seulement.
            meilleures = [(i, j) for i, j in cases if signaux[i][j] == maximum]
            self.position = hasard.choice(meilleures)
        # Avec guidage, l’agent reste sur un maximum local positif.

    def phagocyter(self, particules, debris):
        """Retire un objet des listes partagées et indique sa nature, ou None."""
        if self.position in particules:
            particules.remove(self.position)
            return "particule libre"
        if self.position in debris:
            debris.remove(self.position)
            return "débris"
        return None
