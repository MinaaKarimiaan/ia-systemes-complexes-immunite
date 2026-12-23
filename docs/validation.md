# Démarrage du projet

**Sujet validé par l’enseignante** — simulation multi-agents de la réponse immunitaire.

Comment des agents qui ne perçoivent que leur voisinage parviennent-ils à contenir une infection ? Comment mesurer l’effet d’une deuxième exposition sur la protection du tissu ?

## Première réunion proposée · 20 minutes

| Temps | Décision du groupe | Résultat concret |
|---|---|---|
| 0 à 6 min | Chacun présente une idée et une limite tirées de sa lecture. | Trois notes dans la [fiche de lecture](lectures.md). |
| 6 à 12 min | Jouer ensemble le tour décrit ci-dessous. | Un état de départ et un état d’arrivée attendus. |
| 12 à 17 min | Choisir le langage, le format de la grille, l’ordre des actions et la définition d’une réussite. | Compléter le [modèle commun](modele.md). |
| 17 à 20 min | Confirmer les rôles et fixer la prochaine mise en commun. | Chacun sait quel résultat apporter. |

## Un premier tour sur neuf cases

1. **Ziyang** dessine la grille de la [fiche de Mina](../src/innee/README.md). Il place une cellule infectée et une particule libre sur la case de droite, au signal 5.
2. **Mina** place un macrophage au centre. Pour cet exemple, les signaux restent fixes et le déplacement est guidé. Le macrophage va vers la droite et retire la particule libre.
3. **Sakina** indique ce qu’une cellule dendritique présente sur la case peut reconnaître et note l’alerte. La réponse ciblée reste en attente pendant le délai prévu.

Dans cet exemple, la cellule infectée reste présente à la fin du tour. Le retrait de la particule libre ne suffit donc pas à conclure à la guérison.

## Choix de l’équipe

- [x] Sujet validé par l’enseignante.
- [ ] Mettre en commun les lectures et fixer les règles locales.
- [ ] Confirmer les choix de modélisation et les critères de réussite.
- [ ] Construire le premier tour commun et le tester.
- [ ] Organiser les campagnes A, B et C sur plusieurs graines.

Les valeurs numériques du dessin servent à vérifier le raisonnement. Les paramètres des campagnes et les choix techniques restent à décider ensemble.
