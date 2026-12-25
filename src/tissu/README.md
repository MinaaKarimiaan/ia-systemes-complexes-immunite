# Ziyang · Grille, infection et scénario A

**Pour la première réunion** — lire la revue de Shinde et Kurhekar, dessiner la grille et proposer les états d’une cellule. Préparer un exemple de passage d’un tour au suivant.

**Premier prototype**

- Représenter les cellules fixes, les particules libres mobiles, les ressources et les débris. Distinguer une cellule saine, une cellule infectée et une cellule détruite.
- Décrire le contact par une case commune. Dans le modèle viral simplifié, la cellule infectée peut produire des particules si les ressources le permettent. Une particule libre ne se multiplie pas seule.
- Organiser le temps, les tirages, la conservation de la graine et les échanges du [modèle commun](../../docs/modele.md). Intégrer le signal de Mina et les actions de Sakina.
- Exporter les indicateurs à chaque tour et partager le fichier de résultats. Rendre une même exécution reproductible.

**Expérience A.** Établir la référence d’une première infection modérée. Afficher l’évolution des particules libres et des cellules infectées, puis le taux de réussite sur toutes les graines. Pour la sensibilité, faire varier séparément la fréquence de production dans le modèle.

**Vérifications.** Un tissu sans particule ni cellule infectée doit rester sain en l’absence d’alerte. À graine et paramètres identiques, retrouver les mêmes séries. Une cellule détruite ne change plus d’état dans le modèle sans régénération.
