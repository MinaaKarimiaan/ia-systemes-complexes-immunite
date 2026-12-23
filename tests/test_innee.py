"""Exécuter depuis la racine avec python -m unittest discover -s tests -v."""

from random import Random
import unittest

from src.innee.macrophage import Macrophage
from src.innee.signaux import actualiser_signal, voisins


class TestMacrophage(unittest.TestCase):
    def setUp(self):
        self.agent = Macrophage((1, 1))
        self.carte = [[0, 1, 0], [1, 2, 5], [0, 3, 1]]
        self.hasard = Random(42)

    def test_premier_tour_du_guide(self):
        particules = [(1, 2)]
        self.agent.se_deplacer(self.carte, self.hasard)
        self.assertEqual(self.agent.position, (1, 2))
        self.assertEqual(self.agent.phagocyter(particules, []), "particule libre")
        self.assertEqual(particules, [])

    def test_le_signal_en_bas_change_la_decision(self):
        self.carte[2][1] = 7
        particules = [(1, 2)]
        self.agent.se_deplacer(self.carte, self.hasard)
        self.assertEqual(self.agent.position, (2, 1))
        self.assertIsNone(self.agent.phagocyter(particules, []))
        self.assertEqual(particules, [(1, 2)])

    def test_ignore_une_forte_diagonale_et_ne_traverse_pas_les_bords(self):
        self.carte[0][0] = 100
        self.agent.se_deplacer(self.carte, self.hasard)
        self.assertEqual(self.agent.position, (1, 2))
        self.assertCountEqual(voisins((0, 0), self.carte), [(0, 1), (1, 0)])

    def test_egalite_entre_deux_meilleures_cases(self):
        self.carte[2][1] = 5
        for graine in range(20):
            agent = Macrophage((1, 1))
            agent.se_deplacer(self.carte, Random(graine))
            self.assertIn(agent.position, [(2, 1), (1, 2)])

    def test_guidage_sur_un_maximum_et_patrouille_sans_signal(self):
        self.carte[1][1] = 8
        self.agent.se_deplacer(self.carte, self.hasard)
        self.assertEqual(self.agent.position, (1, 1))
        vide = [[0] * 3 for _ in range(3)]
        self.agent.se_deplacer(vide, self.hasard)
        self.assertIn(self.agent.position, voisins((1, 1), vide))

    def test_guidage_desactive_et_reproductibilite(self):
        def trajet():
            hasard = Random(42)
            agent = Macrophage((1, 1))
            positions = []
            for _ in range(8):
                avant = agent.position
                agent.se_deplacer(self.carte, hasard, p_guidage=0)
                self.assertIn(agent.position, voisins(avant, self.carte))
                positions.append(agent.position)
            return positions

        self.assertEqual(trajet(), trajet())

    def test_une_seule_case(self):
        agent = Macrophage((0, 0))
        agent.se_deplacer([[0]], self.hasard)
        self.assertEqual(agent.position, (0, 0))

    def test_deux_agents_une_seule_particule(self):
        autre = Macrophage((1, 1))
        particules = [(1, 1)]
        self.assertEqual(self.agent.phagocyter(particules, []), "particule libre")
        self.assertIsNone(autre.phagocyter(particules, []))

    def test_priorite_a_la_particule_un_seul_retrait(self):
        particules, debris = [(1, 1)], [(1, 1)]
        self.agent.phagocyter(particules, debris)
        self.assertEqual(debris, [(1, 1)])
        self.assertEqual(self.agent.phagocyter(particules, debris), "débris")
        self.assertEqual(debris, [])


class TestSignal(unittest.TestCase):
    def test_emission_et_diffusion_simultanee(self):
        vide = [[0] * 3 for _ in range(3)]
        carte = actualiser_signal(vide, {(1, 1): 10}, diffusion=0.4, dissipation=0)
        self.assertEqual(carte, [[0, 1, 0], [1, 6, 1], [0, 1, 0]])
        self.assertEqual(vide, [[0] * 3 for _ in range(3)])

    def test_conservation_au_bord_sans_dissipation(self):
        carte = actualiser_signal([[4, 0, 0], [0, 0, 0]], {}, diffusion=1, dissipation=0)
        self.assertEqual(carte, [[2, 1, 0], [1, 0, 0]])

    def test_attenuation_sans_nouvelle_source(self):
        carte = [[0, 10, 0]]
        for tour in range(1, 11):
            carte = actualiser_signal(carte, {})
            self.assertAlmostEqual(sum(carte[0]), 10 * 0.9**tour)
            self.assertGreaterEqual(min(carte[0]), 0)

    def test_parametres_invalides(self):
        with self.assertRaises(ValueError):
            actualiser_signal([[0]], {}, diffusion=1.1)
        with self.assertRaises(ValueError):
            actualiser_signal([[0]], {(1, 1): 4})
        with self.assertRaises(ValueError):
            Macrophage((0, 0)).se_deplacer([[0]], Random(1), p_guidage=-1)


if __name__ == "__main__":
    unittest.main()
