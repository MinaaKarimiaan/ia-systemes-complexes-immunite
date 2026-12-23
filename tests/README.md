# Contrôles à effectuer avant les campagnes

| Responsable | Cas simple | Résultat attendu par construction |
|---|---|---|
| Ziyang | Même configuration et même graine deux fois | Séries identiques |
| Ziyang | Aucune source d’infection, signal nul | Aucune infection spontanée |
| Mina | Exemple 3 × 3, suivi du gradient imposé pour le test | Déplacement à droite |
| Mina | Pas d’émission, signal initial positif, dissipation active | Signal total décroissant sans valeur négative |
| Sakina | Alerte absente ou délai en cours | Aucune activation spécifique prématurée |
| Sakina | Mémoire pour X, exposition à Y | Aucun avantage spécifique à X |
| Groupe | Deux agents visent le même objet | Une seule suppression, comptes jamais négatifs |
| Groupe | Première exposition non résolue | Aucun deuxième épisode pour cette graine |
| Groupe | Arrêt à la durée limite, infection persistante | Échec conservé, temps de résolution manquant |

L’amélioration de B ou la dégradation de C sont des hypothèses à examiner. Les tests de cohérence ne doivent pas imposer le sens des résultats.
