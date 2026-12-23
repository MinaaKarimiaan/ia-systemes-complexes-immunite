# Comment comparer les scénarios

Le protocole ci-dessous est proposé pour la réunion. Les chiffres de méthode sont des points de départ. Le tableau est vide et aucune simulation n’a été réalisée.

## Avant la collecte

- Choisir une durée limite **H** par épisode et une fenêtre de stabilité **W**. Fixer un seuil bas d’inflammation, un seuil minimal de tissu viable et une définition commune de « particule active ». Les documenter avant la campagne.
- Utiliser des essais pilotes distincts pour vérifier que la grille et l’horizon permettent d’observer l’évolution. Fixer ensuite une liste commune de graines aléatoires, par exemple 30 graines. Une graine est un nombre qui permet de rejouer les tirages d’une simulation.
- Conserver par essai la version, les paramètres, la graine et les séries temporelles. Les changements de paramètre ont lieu sur des séries comparables.

## A, B et C

| Variante | Ce qui change | Ce qu’on mesure |
|---|---|---|
| A · Ziyang | Première exposition modérée, sans mémoire préalable | Étendue du foyer, pic et temps de résolution de référence |
| B · Sakina | Deuxième exposition au même identifiant après résolution de A | Effet de la mémoire sur la réussite et le temps de résolution |
| C · Mina | À partir de l’état initial de A, réduire seulement la probabilité de suivre le gradient | Regroupement, résolution, dommages et survie du tissu |

Pour B, garder une copie du tissu après guérison et en faire un double ne différant que par la suppression de la mémoire. Les deux copies reçoivent la même exposition et la même graine de reprise. Le temps repart à zéro pour chaque exposition. Rapporter le nombre de premières expositions résolues sur le total, puis les résultats sur les paires réexposées. Si aucune première exposition ne réussit, B est non évaluable.

## Dictionnaire des mesures

- **Clairance** — aucune particule active et aucune cellule infectée pendant W tours de suite. Compter le tour qui confirme cette fenêtre.
- **Résolution** — les conditions de clairance et une inflammation moyenne inférieure au seuil sont simultanément vérifiées pendant W tours. Mesurer depuis l’exposition. Si H est atteint sans résolution, laisser la durée vide et garder l’essai dans les échecs.
- **Survie simulée** — la fraction de cellules viables reste au-dessus du seuil convenu pendant l’épisode. Cet indicateur décrit le tissu virtuel et sert d’approximation de la survie de l’hôte.
- **Réussite** — résolution au plus tard au tour H et survie simulée. Taux de réussite = 100 × nombre de réussites / nombre d’épisodes évaluables. Taux de survie = 100 × épisodes avec survie / épisodes évaluables.
- **Pic** — maximum de particules actives pendant l’épisode. Compter les cellules infectées dans une série séparée.
- **Confinement** — fraction des cases distinctes qui ont été infectées au moins une fois sur l’épisode. Appuyer cette mesure par des vues de la grille prises aux mêmes tours.
- **Dommages collatéraux** — nombre de cellules saines détruites par inflammation pendant cet épisode. Exclure les cellules déjà infectées. Pour B, repartir du bilan de début de réexposition.

## Restitution

Le fichier [mesures.csv](mesures.csv) accueillera une ligne par épisode. Pour les deux copies de B, préciser « avec » ou « sans » dans la colonne de mémoire et partager un identifiant de paire. Les champs binaires valent 1 ou 0. Une valeur manquante reste vide.

Afficher les effectifs et les taux. Pour les valeurs quantitatives, donner la moyenne et l’écart-type entre graines. Pour les temps, préciser combien d’épisodes ont atteint la résolution. Pour B, comparer aussi les durées sur les paires résolues dans les deux conditions. Ne jamais donner un temps nul aux échecs.

**Sensibilité.** Autour de A, choisir une valeur basse, une valeur de référence et une valeur haute pour un seul paramètre à la fois. Ziyang examine la fréquence de production, Mina la diffusion, Sakina le délai d’activation. Les autres paramètres et la liste des graines restent identiques. Tracer le taux de réussite et les dommages selon le paramètre étudié. Si la réussite change brutalement, répéter autour de cette zone avant de conclure à un seuil.
