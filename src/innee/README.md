# Mina · Comment les défenses trouvent-elles le foyer ?

La **réponse innée** est la première ligne de défense du modèle. Tu t’occupes des macrophages, des signaux chimiques et de l’effet de l’inflammation sur les cellules saines. Ton objectif est de montrer qu’un groupe peut se concentrer autour du danger sans que personne ne lui indique où aller.

## À faire maintenant sur papier

1. Lis la [fiche de lecture sur Bayani et ses collègues](../../docs/lectures.md). Repère ce qu’est la chimiotaxie, c’est-à-dire un déplacement guidé par un signal chimique.
2. Dessine la grille ci-dessous. Les nombres sont des forces de signal fictives. M représente un macrophage placé sur une case de niveau 2. On autorise uniquement les déplacements en haut, en bas, à gauche ou à droite.
3. Demande à tes collègues de choisir le déplacement, puis remplace tous les nombres par 0 et recommence. Explique la différence.

| | | |
|:---:|:---:|:---:|
| 0 | 1 | 0 |
| 1 | **M · 2** | **5** |
| 0 | 3 | 1 |

**Dans un tour guidé**, le macrophage avance à droite. Le signal 5 est le plus élevé parmi les quatre voisins et dépasse le niveau 2 de départ. Le macrophage ne voit pas le reste du tissu. Si tous les niveaux sont nuls, il patrouille au hasard. Si plusieurs voisins meilleurs sont à égalité, il choisit au hasard entre eux.

## Ce que tu développeras pour le premier prototype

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
