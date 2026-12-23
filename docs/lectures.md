# Premières lectures en modélisation multi-agents

**Objectif de la réunion** — chacun explique pendant deux minutes ce que sa source modélise, une idée réutilisable et une limite. Cette synthèse de départ s’appuie sur les résumés et extraits consultés. Lire les articles et comparer les choix avant de figer les règles.

## Ziyang · Choisir l’échelle

Shinde, S. B. et Kurhekar, M. P. (2018). [Review of the systems biology of the immune system using agent-based models](https://doi.org/10.1049/iet-syb.2017.0073). *IET Systems Biology*, 12(3), 83–92.

Cette revue compare plusieurs simulateurs. Les mécanismes représentés et les espaces simulés varient selon la question posée. Certains simulateurs omettent la mémoire, ce qui empêche d’y étudier directement une seconde exposition.

**Choix à discuter.** Une seule grille permet de voir où le foyer s’étend. Comment conserver un mécanisme de mémoire sans devoir décrire la circulation entre plusieurs organes ?

## Mina · Expliquer un regroupement local

Bayani, A., Dunster, J. L., Crofts, J. J. et Nelson, M. R. (2020). [Spatial considerations in the resolution of inflammation: Elucidating leukocyte interactions via an experimentally-calibrated agent-based model](https://doi.org/10.1371/journal.pcbi.1008413). *PLOS Computational Biology*, 16(11), e1008413.

Les auteurs combinent des cellules suivies individuellement et des médiateurs répartis dans l’espace. Ils étudient le déplacement guidé par des signaux chimiques et la résolution de l’inflammation. Leur étude accorde un rôle particulier à la migration des neutrophiles.

**Choix à discuter.** Dans notre modèle réduit, nous proposons de tester le guidage des macrophages. Ce choix simplifie les rôles cellulaires. Il faudra le signaler à l’oral et éviter de transposer les valeurs expérimentales de l’article.

## Sakina · Relier les deux réponses

Folcik, V. A., An, G. C. et Orosz, C. G. (2007). [The Basic Immune Simulator: An agent-based model to study the interactions between innate and adaptive immunity](https://doi.org/10.1186/1742-4682-4-39). *Theoretical Biology and Medical Modelling*, 4, 39.

Le Basic Immune Simulator distingue trois espaces virtuels et représente l’interaction entre cellules, médiateurs et anticorps. Les auteurs étudient qualitativement la manière dont la réponse initiale influence la réponse adaptative.

**Choix à discuter.** Relier les deux modules par une alerte portant l’identité de l’antigène. Un délai remplace le trajet vers le ganglion. Le mécanisme de mémoire du scénario B sera une hypothèse supplémentaire de notre groupe.

## Lecture complémentaire · Reconnaissance

Seiden, P. E. et Celada, F. (1992). [A model for simulating cognate recognition and response in the immune system](https://pubmed.ncbi.nlm.nih.gov/1287364/). *Journal of Theoretical Biology*, 158(3), 329–357.

Ce travail représente les interactions de cellules, antigènes et anticorps au moyen d’un automate cellulaire généralisé. Il offre un point de comparaison avec un système d’agents. Nous pouvons résumer la reconnaissance à la correspondance de deux identifiants fictifs. Cette convention laisse de côté la diversité des affinités.

## Conclusion provisoire

Nous proposons de conserver les comportements nécessaires aux questions du groupe. L’espace sert à observer le confinement. Le signal local explique comment des cellules se regroupent. L’identité de l’antigène et la mémoire permettent une comparaison contrôlée. Le groupe choisira les seuils de mesure avant de lancer les essais. Aucun de ces articles ne fournit de résultats pour notre simulation.

| Lecture | Règle retenue après discussion | Limite à présenter | Page ou figure à citer |
|---|---|---|---|
| Ziyang | | | |
| Mina | | | |
| Sakina | | | |
