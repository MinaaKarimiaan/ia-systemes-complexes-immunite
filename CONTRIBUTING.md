# Travailler à trois sur GitHub

## Organisation proposée

La branche `main` contient la version relue. Chacun travaille sur sa branche. Les fichiers partagés, en particulier la définition des mesures, se modifient après discussion.

| Personne | Branche | Dossier principal |
|---|---|---|
| Mina | `mina/innee` | `src/innee/` |
| Ziyang | `ziyang/tissu` | `src/tissu/` |
| Sakina | `sakina/adaptative` | `src/adaptative/` |

**Ce dépôt est public.** Tout le monde peut le consulter et le cloner. Les personnes qui veulent contribuer sans accès en écriture peuvent proposer des changements depuis une copie personnelle (*fork*). Pour écrire directement sur les branches du groupe, Ziyang et Sakina doivent avoir accepté une invitation comme collaborateurs. Vérifier leurs identifiants avant de les inviter.

Les fichiers, les tâches et les discussions sont publics. Garder les coordonnées personnelles, les identifiants de connexion et les documents de cours hors du dépôt.

## Depuis GitHub

Une fois invité, choisir sa branche dans le menu des branches, ouvrir sa fiche et la modifier avec le crayon. Vérifier la branche avant d’enregistrer. Ouvrir une *pull request* vers `main`, expliquer ce qui change et demander une relecture. Le groupe peut utiliser ce parcours dès la relecture des documents.

## Depuis le terminal

Après publication des branches, cloner le dépôt une seule fois. Exemple pour Mina, à adapter avec la branche et le chemin du tableau.

```bash
git clone https://github.com/MinaaKarimiaan/ia-systemes-complexes-immunite.git
cd ia-systemes-complexes-immunite
git switch mina/innee
git pull --ff-only
```

Après modification de la fiche, vérifier les changements puis les envoyer sur sa branche.

```bash
git diff
git add src/innee/README.md
git commit -m "Préciser le déplacement des macrophages"
git push -u origin mina/innee
```

Pour récupérer la version commune sur sa branche après une fusion, commencer avec un dossier de travail propre, puis lancer `git fetch origin` et `git merge origin/main`. Résoudre ensemble les éventuels conflits. Comparer les résultats en indiquant toujours la version et la graine.
