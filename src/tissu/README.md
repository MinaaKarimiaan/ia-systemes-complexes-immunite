# Ziyang · Grille, infection et scénario A

## Prototype du tissu

Ce prototype Java permet de suivre la propagation d’une infection sur une grille de **100 × 100 cases**. L’interface web affiche les cellules saines, les cellules infectées et les particules virales à chaque tour.

### Lancer la simulation

Avec un JDK 17 ou plus récent, lancer la commande suivante depuis la racine du dépôt.

```sh
sh src/tissu/dev.sh
```

Ouvrir [la simulation locale](http://127.0.0.1:8080/) et cliquer sur **Démarrer**. Si le port est occupé, utiliser `sh src/tissu/dev.sh 8081` et ouvrir l’adresse indiquée dans le terminal. Arrêter le serveur avec `Ctrl+C`.

- **Pause** suspend le défilement. **Un tour** permet alors d’avancer d’un seul tour et **Reprendre** relance le défilement.
- **Infecter** ajoute une nouvelle vague en conservant l’état courant. Survoler une case pour voir ses coordonnées, l’état de sa cellule et le nombre de particules présentes.
- **Réinit.** rétablit les 10 000 cellules saines et remet le compteur à zéro. La simulation s’arrête lorsque toutes les cellules sont infectées.

### Règles du prototype

Chaque case contient une cellule fixe. Les coordonnées commencent à zéro. Plusieurs particules peuvent partager une case. Au démarrage, le moteur choisit au hasard un segment de **30 cases consécutives** sur la dernière ligne et place une particule sur chacune.

1. Chaque particule choisit son action. Sur une cellule saine, elle a une chance sur 30 d’attaquer sur place. Sinon, elle tente un pas dans l’une des quatre directions orthogonales. Si le pas la ferait sortir de la grille, elle reste sur place.
2. Le moteur résout les attaques. Seule la première attaque réussie sur une cellule saine change son état. La cellule reste infectée jusqu’à la réinitialisation.
3. Chaque nouvelle infection ajoute une particule sur la même case. La particule initiale reste présente. Les nouvelles particules agissent à partir du tour suivant.

Pour une seule vague, le nombre de particules est donc égal à **30 + le nombre de cellules infectées**. Cette règle simplifiée sert à vérifier le fonctionnement de la grille. La production par les cellules déjà infectées et la gestion des ressources restent à intégrer selon le [modèle commun](../../docs/modele.md). Les modules immunitaires sont désactivés dans cette version.

### Organisation du code

- [Simulation.java](simulationServeur/src/simulation/Simulation.java) initialise la grille, introduit les particules et coordonne les tours. [Grid.java](simulationServeur/src/simulation/model/Grid.java) gère les coordonnées et les limites.
- [TissueCell.java](simulationServeur/src/simulation/model/TissueCell.java) conserve l’état d’une cellule. [VirusParticle.java](simulationServeur/src/simulation/model/VirusParticle.java) gère la position et les actions d’une particule.
- [SimulationServer.java](simulationServeur/src/simulation/web/SimulationServer.java) fournit l’instantané en JSON via `GET /api/state`. Les requêtes `POST /api/infect`, `POST /api/step` et `POST /api/reset` renvoient le nouvel état après chaque opération.
- [index.html](simulationAPP/index.html) décrit la page et [style.css](simulationAPP/style.css) définit son apparence. [app.js](simulationAPP/app.js) gère les commandes et les statistiques. [board.js](simulationAPP/board.js) dessine la grille et affiche le contenu des cases.

Après une modification de l’interface, actualiser la page. Pour une modification Java, redémarrer le serveur.

## Travail prévu avec le groupe

**Pour la première réunion** — lire la revue de Shinde et Kurhekar, dessiner la grille et proposer les états d’une cellule. Préparer un exemple de passage d’un tour au suivant.

**Premier prototype**

- Représenter les cellules fixes, les particules libres mobiles, les ressources et les débris. Distinguer une cellule saine, une cellule infectée et une cellule détruite.
- Décrire le contact par une case commune. Dans le modèle viral simplifié, la cellule infectée peut produire des particules si les ressources le permettent. Une particule libre ne se multiplie pas seule.
- Organiser le temps, les tirages, la conservation de la graine et les échanges du [modèle commun](../../docs/modele.md). Intégrer le signal de Mina et les actions de Sakina.
- Exporter les indicateurs à chaque tour et partager le fichier de résultats. Rendre une même exécution reproductible.

**Expérience A.** Établir la référence d’une première infection modérée. Afficher l’évolution des particules libres et des cellules infectées, puis le taux de réussite sur toutes les graines. Pour la sensibilité, faire varier séparément la fréquence de production dans le modèle.

**Vérifications.** Un tissu sans particule ni cellule infectée doit rester sain en l’absence d’alerte. À graine et paramètres identiques, retrouver les mêmes séries. Une cellule détruite ne change plus d’état dans le modèle sans régénération.
