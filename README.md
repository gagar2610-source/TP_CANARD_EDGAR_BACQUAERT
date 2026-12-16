# TP Canard – R3.04 Design patterns

TP de R3.04 (BUT 2) : un simulateur de canards en Java qui sert à mettre en pratique plusieurs design patterns.

Le code est dans `TP_CANARD/src/`. Chaque partie du TP a son propre package, complet et autonome (il contient tout le code de la partie précédente plus les nouvelles classes) :

| Package | Contenu |
|---|---|
| `Partie1` | Les canards (`Cancaneur`, `Colvert`, `Mandarin`, `Appelant`, `CanardEnPlastique`) et le simulateur |
| `Partie2` | Adaptateur : `Oie` et `AdaptateurDOie` |
| `Partie3` | Décorateur : `CompteurDeCouacs` |
| `Partie4` | Fabrique abstraite : `FabriqueDeCanardsAbstraite`, `FabriqueDeCanards`, `FabriqueDeComptage` |
| `Partie5` | Composite : `Troupe` |
| `Partie6` | Observateur : `CouacObservable`, `Observable`, `Observateur`, `Cancanologue` |
| `Partie7` | Visiteur : `Visitable`, `Visitor`, `VisitorCompteurNoeudFeuille` |

Pour lancer une partie, exécuter la classe `SimulateurDeCanard` du package voulu (par exemple dans Eclipse).

Auteur : Edgar Bacquaert
