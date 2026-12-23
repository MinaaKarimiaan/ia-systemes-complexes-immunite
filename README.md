# Simulation multi-agents de la réponse immunitaire

**IA et systèmes complexes · 2026/2027 · Mina, Ziyang et Sakina**<br>
**Sujet validé par l’enseignante.** La prochaine étape consiste à mettre en commun les lectures et à préparer un premier tour de simulation.

> Comment des cellules qui ne perçoivent que leur voisinage peuvent-elles contenir une infection tout en préservant le tissu ? Que change la mémoire lors d’une seconde exposition ?

Sur une grille représentant un tissu, une cellule infectée donne l’alerte. Des macrophages suivent le signal. Une réponse ciblée se déclenche ensuite et peut laisser une mémoire. Chaque agent applique une règle locale. Le confinement du foyer et la vitesse de retour à l’équilibre se mesurent à l’échelle de la grille.

## Essayer la partie de Mina

Sur la branche `mina/innee`, ouvrir [demo_mina.py](demo_mina.py) dans VS Code et choisir **Run Python File**. Depuis le terminal, lancer `python demo_mina.py` sous Windows ou `python3 demo_mina.py` sous macOS ou Linux. Le prototype fonctionne avec la bibliothèque standard de Python.

**Premier défi** — passer `SIGNAL_BAS` de 3 à 7 et prédire la prochaine case de l’agent. Le [parcours de prise en main](src/innee/README.md) explique le résultat et le deuxième exercice sur les signaux. Le moteur commun et les campagnes A, B et C restent à intégrer.

## Pour la première réunion

1. Lire le [guide illustré](docs/guide.pdf) et se répartir les [articles](docs/lectures.md). Chacun rapporte une idée de règle et une limite.
2. Utiliser la [fiche de démarrage](docs/validation.md) pour jouer un tour sur papier et choisir les simplifications.
3. Fixer les échanges entre les trois modules et les critères de réussite. Construire un premier exemple en commun, puis comparer les scénarios sur plusieurs graines aléatoires.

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

Le support de cours indique les éléments du modèle à décrire, la simulation, l’évaluation du comportement émergent et la présentation. Le thème est validé. Les règles précises, les mesures et la répartition restent des choix d’équipe. Nous travaillons sur un modèle pédagogique abstrait, sans prétention de prédiction médicale.
