"""Dégâts collatéraux dans le modèle de tissu, en unités de simulation."""

from math import isfinite


class DegatsInflammation:
    """Suit l’exposition des cellules saines sur une grille fixe sans régénération."""

    def __init__(self, seuil=5.0, tours_consecutifs=3):
        if not isfinite(seuil) or seuil <= 0:
            raise ValueError("Le seuil doit être positif et fini.")
        if type(tours_consecutifs) is not int or tours_consecutifs < 1:
            raise ValueError("La durée doit être un nombre entier de tours positif.")
        self.seuil = seuil
        self.tours_consecutifs = tours_consecutifs
        self._exposition = {}
        self._pertes = set()

    @property
    def total_pertes(self):
        return len(self._pertes)

    def avancer(self, signaux, cellules_saines):
        """Calcule les nouvelles pertes d’un tour, sans modifier la grille ni le tissu.

        Le moteur fournit le champ actualisé et les positions (ligne, colonne)
        des cellules encore saines. Il applique ensuite les pertes retournées.
        """
        exposition_suivante = {}
        nouvelles_pertes = set()
        for position in set(cellules_saines) - self._pertes:
            ligne, colonne = position
            if not (0 <= ligne < len(signaux) and 0 <= colonne < len(signaux[ligne])):
                raise ValueError(f"Cellule en dehors de la grille : {position}")
            if signaux[ligne][colonne] < self.seuil:
                continue
            tours = self._exposition.get(position, 0) + 1
            if tours == self.tours_consecutifs:
                nouvelles_pertes.add(position)
            else:
                exposition_suivante[position] = tours

        # Seules les séries d’exposition encore en cours passent au tour suivant.
        self._exposition = exposition_suivante
        self._pertes.update(nouvelles_pertes)
        return nouvelles_pertes


if __name__ == "__main__":
    degats = DegatsInflammation()
    # La case (0, 0) est saine et la case (0, 1) est déjà infectée.
    for tour, signal in enumerate([5, 4, 5, 5, 5, 5], start=1):
        nouvelles = degats.avancer([[signal, 10]], cellules_saines={(0, 0)})
        print(
            f"Tour {tour} | Signal {signal} | "
            f"Nouvelles pertes {len(nouvelles)} | Total {degats.total_pertes}"
        )
