# Simulation multi-agents de la réponse immunitaire

**IA et systèmes complexes · 2026/2027 · Mina, Ziyang et Sakina**<br>
**Étape actuelle — revue de littérature et validation du scénario.** Le simulateur reste à développer après accord de l’enseignante.

> Comment des cellules qui ne perçoivent que leur voisinage peuvent-elles contenir une infection tout en préservant le tissu ? Que change la mémoire lors d’une seconde exposition ?

Sur une grille représentant un tissu, une cellule infectée donne l’alerte. Des macrophages suivent le signal. Une réponse ciblée se déclenche ensuite et peut laisser une mémoire. Chaque agent applique une règle locale. Le confinement du foyer et la vitesse de retour à l’équilibre se mesurent à l’échelle de la grille.

## Pour la première réunion

1. Lire le [guide illustré](docs/guide.pdf) et se répartir les [articles](docs/lectures.md). Chacun rapporte une idée de règle et une limite.
2. Relire la [proposition pour l’enseignante](docs/validation.md). Décider ensemble des simplifications. Demander son accord et consigner sa réponse.
3. Après validation, fixer les échanges entre les trois modules et les critères de réussite. Construire un premier exemple en commun, puis comparer les scénarios sur plusieurs graines aléatoires.

| Responsable | Module | Expérience à présenter |
| --- | --- | --- |
| Ziyang | [Tissu, cellules et infection](src/tissu/README.md) | A · Peut-on contenir une première infection ? |
| Mina | [Macrophages et inflammation](src/innee/README.md) | C · Que change une défense moins bien guidée ? |
| Sakina | [Alerte, lymphocytes et mémoire](src/adaptative/README.md) | B · Quel est l’effet de la mémoire lors d’une réinfection ? |

Chaque personne prépare ses tests, une figure, une interprétation et cinq minutes d’oral. Le groupe relit les résultats ensemble. L’ordre A, C, B suit ici l’enchaînement des mécanismes dans le tissu.

## Repères

- [Tableau des tâches et calendrier relatif](docs/taches.md)
- [Échanges entre les modules](docs/modele.md) et [tests communs](tests/README.md)
- [Plan d’expériences](experiences/README.md) et [tableau de collecte vide](experiences/mesures.csv)
- [Plan des 15 minutes](presentation/README.md)
- [Travailler sur GitHub](CONTRIBUTING.md)

Le support de cours indique les éléments du modèle à décrire, la simulation, l’évaluation du comportement émergent et la présentation. Le choix du thème, les règles précises, les mesures et la répartition restent nos propositions. Nous travaillons sur un modèle pédagogique abstrait, sans prétention de prédiction médicale.
