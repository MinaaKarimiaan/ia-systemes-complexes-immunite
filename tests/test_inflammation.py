import unittest

from src.innee.inflammation import DegatsInflammation
from src.innee.signaux import actualiser_signal


class TestDegatsInflammation(unittest.TestCase):
    def test_le_seuil_compte_et_le_total_ne_compte_pas_deux_fois(self):
        degats = DegatsInflammation(seuil=5, tours_consecutifs=2)
        grille = [[5, 10]]
        saines = [(0, 0), (0, 0)]  # La seconde case n’est pas saine.
        self.assertEqual(degats.avancer(grille, saines), set())
        self.assertEqual(degats.avancer(grille, saines), {(0, 0)})
        self.assertEqual(degats.avancer(grille, saines), set())
        self.assertEqual(degats.total_pertes, 1)
        self.assertEqual(grille, [[5, 10]])
        self.assertEqual(saines, [(0, 0), (0, 0)])

    def test_une_baisse_du_signal_interrompt_la_serie(self):
        degats = DegatsInflammation()
        for signal in [5, 5, 4, 5, 5]:
            self.assertEqual(degats.avancer([[signal]], {(0, 0)}), set())
        self.assertEqual(degats.avancer([[5]], {(0, 0)}), {(0, 0)})

    def test_une_cellule_qui_n_est_plus_saine_sort_du_suivi(self):
        degats = DegatsInflammation(tours_consecutifs=2)
        degats.avancer([[5]], {(0, 0)})
        self.assertEqual(degats.avancer([[5]], set()), set())
        self.assertEqual(degats.avancer([[5]], {(0, 0)}), set())

    def test_le_champ_diffuse_peut_alimenter_le_compteur(self):
        degats = DegatsInflammation(seuil=0.5, tours_consecutifs=2)
        grille = actualiser_signal([[0, 0, 0]], {(0, 1): 10})
        saines = {(0, 0), (0, 2)}
        self.assertEqual(degats.avancer(grille, saines), set())
        grille = actualiser_signal(grille, {(0, 1): 10})
        self.assertEqual(degats.avancer(grille, saines), saines)
        self.assertEqual(degats.total_pertes, 2)
