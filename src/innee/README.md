# Mina · Comment les défenses trouvent-elles le foyer ?

La **réponse innée** est la première ligne de défense du modèle. Tu t’occupes des macrophages, des signaux chimiques et de l’effet de l’inflammation sur les cellules saines. Ton objectif est de montrer qu’un groupe peut se concentrer autour du danger sans que personne ne lui indique où aller.

## Démarrer dans Visual Studio Code

**Python** exécute la simulation. **Visual Studio Code** permet de modifier et de lancer les fichiers. **GitHub** héberge les versions partagées. Cette première partie utilise uniquement la bibliothèque standard de Python. Les autres membres pourront décider avec toi si vous souhaitez introduire Mesa pour le moteur commun.

1. Installer [Python 3](https://www.python.org/downloads/), [Visual Studio Code](https://code.visualstudio.com/) et l’[extension Python de Microsoft](https://marketplace.visualstudio.com/items?itemName=ms-python.python). Le prototype a été testé avec Python 3.12.
2. Récupérer la branche `mina/innee`. Pour commencer sans Git, prendre l’archive de **cette branche**, la décompresser, puis ouvrir le dossier qui contient `demo_mina.py` avec **Fichier → Ouvrir le dossier**. Pour travailler à plusieurs, préférer la méthode Git ci-dessous.
3. Dans la palette de commandes de VS Code (`Ctrl+Maj+P` ou `Cmd+Maj+P`), choisir **Python: Select Interpreter**, puis Python 3.
4. Ouvrir [demo_mina.py](../../demo_mina.py) à la racine du projet. Cliquer sur **▶ Run Python File** en haut à droite. Les deux grilles apparaissent dans le terminal. [Guide Microsoft](https://code.visualstudio.com/docs/python/python-tutorial)

<details>
<summary>Avec Git, comment récupérer le projet et la bonne branche ?</summary>

Dans un terminal, pour une première installation avec [Git](https://git-scm.com/downloads), depuis le dossier qui accueillera le projet, exécuter les commandes suivantes.

```bash
git clone --branch mina/innee https://github.com/MinaaKarimiaan/ia-systemes-complexes-immunite.git
cd ia-systemes-complexes-immunite
```

Si le dépôt est **déjà cloné**, ouvrir le dossier existant, enregistrer les changements en cours et utiliser plutôt ces commandes.

```bash
git status
git fetch origin
git switch mina/innee
git pull --ff-only origin mina/innee
```

Vérifier que `git branch --show-current` affiche `mina/innee`. Dans VS Code, ouvrir le dossier du projet. Les commandes ci-dessous s’exécutent à la racine, là où se trouve `demo_mina.py`.

</details>

## Exercice 1 · Prédire le prochain déplacement

1. Lis la [fiche de lecture sur Bayani et ses collègues](../../docs/lectures.md). Repère ce qu’est la chimiotaxie, c’est-à-dire un déplacement guidé par un signal chimique.
2. Dessine la grille ci-dessous. Les nombres sont des forces de signal fictives. M représente un macrophage placé sur une case de niveau 2. On autorise uniquement les déplacements en haut, en bas, à gauche ou à droite.
3. Demande à tes collègues de choisir le déplacement, puis remplace tous les nombres par 0 et recommence. Explique la différence.

| | | |
|:---:|:---:|:---:|
| 0 | 1 | 0 |
| 1 | **M · 2** | **5** |
| 0 | 3 | 1 |

**Dans un tour guidé**, le macrophage avance à droite. Le signal 5 est le plus élevé parmi les quatre voisins et dépasse le niveau 2 de départ. Le macrophage ne voit pas le reste du tissu. Si tous les niveaux sont nuls, il patrouille au hasard. Si plusieurs voisins meilleurs sont à égalité, il choisit au hasard entre eux.

### Comment Python lit ta grille

Les cases sont repérées par un couple `(ligne, colonne)`. Python compte à partir de zéro. Dans une grille de trois lignes, les indices sont 0, 1 et 2.

- `agent = Macrophage((1, 1))` crée un agent au centre. `Macrophage` est la classe qui définit son comportement. `agent` est l’exemplaire utilisé dans cet exercice.
- `agent.se_deplacer(signaux, hasard, PROBA_GUIDAGE)` change sa position. Dans la [classe Macrophage](macrophage.py), `self.position` désigne la position de l’agent qui exécute la méthode. Il reçoit uniquement le champ de signaux et les paramètres de décision.
- `agent.phagocyter(particules, debris)` lui permet ensuite de retirer au plus un objet sur sa case. Il donne la priorité à une particule libre. La méthode renvoie `None` si la case est vide.

### Tes trois essais

Change un seul réglage à la fois dans `demo_mina.py`. Enregistre le fichier et relance-le à chaque essai.

| Réglage | Décision | Particules restantes |
|---|---|---|
| `SIGNAL_BAS = 3` | Départ (1, 1), arrivée (1, 2), à droite | 0 |
| `SIGNAL_BAS = 7` | Départ (1, 1), arrivée (2, 1), en bas | 1 |
| `SIGNAL_BAS = 5` | Égalité entre la droite et le bas. Le tirage choisit une des deux cases. | 0 ou 1 selon le tirage |

Dans les trois essais, la particule commence sur la case de droite. **Le macrophage se dirige vers un signal, qui peut l’éloigner d’une cible.** Retirer la particule libre laisse intacte la cellule tissulaire, qui sera gérée par le module de Ziyang.

Pour observer la patrouille, remets `SIGNAL_BAS = 3`, puis passe `PROBA_GUIDAGE` à `0.0`. La graine dans `Random(42)` permet de reproduire les tirages. Pour essayer une autre suite, change 42. Dans ce prototype, un agent guidé reste sur place si son niveau est positif et qu’aucun voisin ne le dépasse. Sur un voisinage entièrement à zéro il patrouille.

**Astuce de débogage** — dans `demo_mina.py`, clique dans la marge à gauche de `agent.se_deplacer(...)` pour placer un point d’arrêt. Lance le débogage avec F5 et choisis le fichier Python courant. Observe `agent.position` dans les variables, puis appuie sur F10 pour exécuter la ligne et voir la nouvelle position.

## Exercice 2 · Regarder le signal se répartir

Ouvre [signaux.py](signaux.py) et lance-le avec le même bouton ▶. Une seule alerte de 10 unités fictives est émise au centre de la grille. À chaque tour, 40 % du signal est réparti dans les quatre directions, puis 10 % du signal total disparaît. Ces valeurs illustrent la règle. Elles ne constituent pas des paramètres biologiques.

Au premier tour, le centre conserve 6 unités avant dissipation. Les quatre voisins reçoivent chacun 1 unité. Après dissipation, il reste 5,4 au centre et 0,9 par voisin. La somme passe ensuite de 9 à 8,1 puis 7,29. Pour vérifier le rôle de la dissipation, remplace la ligne `carte = actualiser_signal(carte, sources)` par `carte = actualiser_signal(carte, sources, dissipation=0)`. La somme reste à 10.

## Vérifier le code

| Action | Windows | macOS ou Linux |
|---|---|---|
| Déplacement | `python demo_mina.py` | `python3 demo_mina.py` |
| Diffusion | `python src/innee/signaux.py` | `python3 src/innee/signaux.py` |
| Tests | `python -m unittest discover -s tests -v` | `python3 -m unittest discover -s tests -v` |

Les [tests](../../tests/test_innee.py) vérifient entre autres les bords, les égalités, la diffusion et le retrait unique d’un objet.

## Exercice 3 · Compter les dégâts de l’inflammation

Lance `python3 src/innee/inflammation.py` (ou `python src/innee/inflammation.py` sous Windows). Une cellule saine est perdue si le signal sur sa case atteint **5 unités de simulation ou plus pendant 3 tours consécutifs**. Ces valeurs servent au premier essai. L’équipe pourra ajuster les paramètres `seuil` et `tours_consecutifs` après les essais pilotes.

Dans la démo, le signal passe par **5, 4, 5, 5, 5, 5**. Le 4 interrompt la première série. La cellule saine est donc comptée au tour 5, quand elle atteint trois tours consécutifs au seuil. Au tour 6, le total reste à une perte. La cellule voisine, déjà infectée, est exclue du calcul des pertes de cellules saines.

## Pour intégrer le prototype

Le moteur commun devra transmettre la grille des signaux du tour, les émissions par case, les objets disponibles et le générateur aléatoire. La fonction `actualiser_signal` renvoie une nouvelle grille. Le moteur doit l’appeler une fois par tour pour tous les agents. Les coordonnées sont toujours dans l’ordre `(ligne, colonne)`.

Dans l’exercice, les listes de positions sont modifiées directement et peuvent contenir plusieurs objets par case. En équipe, il faudra décider avec Ziyang et Sakina comment arbitrer les retraits concurrents.

Pour les dommages, le moteur crée un objet `DegatsInflammation` pour chaque simulation. Une fois par tour, il appelle `avancer(signaux, cellules_saines)` avec le champ actualisé et les positions des cellules encore saines. La méthode renvoie les nouvelles pertes. Le moteur marque alors ces cellules comme détruites et peut exporter `total_pertes`. Le modèle actuel suppose une cellule par case et aucune régénération. La comparaison A/C reste à réaliser après l’intégration.

### Feuille de route

| Étape | Ce que tu fais | Comment vérifier |
|---|---|---|
| Alerte | Récupère les positions des cellules infectées auprès de Ziyang. Augmente le signal sur ces cases. | Avec une seule source, le signal apparaît autour d’elle. |
| Diffusion | Répartis une partie du signal entre les voisins. Fais-en disparaître une partie à chaque tour. | Sans nouvelle émission, la quantité totale baisse. Aucune valeur négative. |
| Déplacement | Choisis entre suivi du signal local et patrouille aléatoire. | Sur le dessin en mode guidé, M se déplace à droite. |
| Nettoyage | Sur la case atteinte, retire une particule libre ou un débris disponible. Un macrophage actif peut aussi émettre un signal. | Deux macrophages ne peuvent pas retirer deux fois le même objet. |
| Dommages | Si une case saine subit une inflammation excessive et prolongée selon le critère commun, signale sa perte. | Compte séparément les pertes de cellules saines et celles des cellules déjà infectées. |

**Qui fournit quoi ?** Ziyang maintient la grille, les états, les particules et le générateur aléatoire. Tu lui rends les retraits, les dommages et une carte des signaux. Sakina gère la reconnaissance, les anticorps et la mémoire. Une cible déjà retirée ne doit pas être comptée deux fois.

## Ton expérience C

Compare le cas A à un cas où les macrophages suivent moins souvent le gradient. Utilise les mêmes conditions initiales et la même liste de graines. Ne change que la probabilité de suivre le signal. Garde la variation de la diffusion pour une analyse séparée.

Prépare une image du tissu au même instant dans A et C, puis un graphique des taux de réussite et des pertes sur l’ensemble des essais. Un cas isolé illustre un mécanisme. Les répétitions indiquent s’il est fréquent.

**Question pour l’oral.** Si les macrophages éliminent plus vite les particules mais que le tissu perd davantage de cellules saines, quel scénario protège le mieux le tissu ? Présente les deux indicateurs et leurs limites.

## Une explication à reprendre à l’oral

« Dans ma partie, chaque macrophage prend sa décision à partir de quatre cases. Il peut suivre le signal le plus fort ou patrouiller au hasard. Si plusieurs macrophages se concentrent autour du foyer, c’est une conséquence de leurs décisions locales. Pour voir si cette coordination est utile, je compare le temps de résolution et les dégâts quand le guidage fonctionne bien ou moins bien. »
