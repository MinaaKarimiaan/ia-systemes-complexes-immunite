# Modèle proposé pour la réunion

Le modèle se limite à un tissu abstrait et à des unités arbitraires. Le groupe décide des valeurs après la discussion bibliographique et fait valider le scénario avant l’implémentation.

## Qui connaît quoi ?

Chaque case porte une cellule tissulaire, une quantité de ressources, des débris et une intensité inflammatoire. Les particules libres et les cellules immunitaires peuvent se déplacer. Un champ représente les anticorps. Les agents mobiles accèdent à leur case et aux quatre voisines qui existent sur la grille. Un agent en bord de grille ne traverse pas le bord opposé.

| Partie | Lit | Produit pour le groupe |
| --- | --- | --- |
| Ziyang | Configuration, graine et actions locales | Grille du tour, contacts, états tissulaires, particules, ressources et débris |
| Mina | Grille, sources d’alerte et signal local | Carte du signal, positions des macrophages, retraits et pertes inflammatoires |
| Sakina | Contacts, identifiant d’antigène, mémoire et délais | Alertes, lymphocytes actifs, neutralisations, cibles des CD8+ et mémoire |

## Un tour à jouer ensemble sur papier

1. Ziyang affiche l’état de départ. Chaque cellule infectée peut émettre une alerte. Les agents proposent des déplacements à partir du voisinage. Les particules libres se déplacent aléatoirement.
2. Mina met à jour le champ de signal. Pour la diffusion, toutes les cases lisent la même carte précédente. Les macrophages choisissent une case et proposent des retraits.
3. Sakina repère les rencontres, actualise les délais et propose les actions spécifiques. La présentation de l’antigène est modélisée comme un contact local. Le ganglion reste implicite.
4. Ziyang applique les retraits une seule fois par cible. Seules les particules encore actives participent à l’infection par contact. Seules les cellules déjà infectées au début du tour et encore vivantes peuvent émettre de nouvelles particules. Les nouveaux agents agiront au tour suivant.
5. Les pertes sont attribuées à une cause unique. En cas de conflit, traiter les cibles déjà infectées séparément des pertes de cellules saines. Puis enregistrer les mesures.

Le moteur gère le temps et les conflits. Il ne communique jamais les coordonnées du foyer à tous les agents. Le groupe doit pouvoir expliquer comment une organisation globale apparaît à partir des informations locales.

## Choix à figer ensemble

- Langage commun, bibliothèques et unité de temps simulée.
- Taille de grille, état de départ, durée limite et stratégie de tirage en cas d’égalité.
- Critères de fin d’un épisode, de perte du tissu et de réussite.
- Conditions de reprise pour B et unique changement par rapport à A pour C.
- Visualisation minimale par cartes et courbes. Une interface interactive reste une extension possible.
