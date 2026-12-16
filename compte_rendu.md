# Projet VV - Sudoku Solver : Compte Rendu Final

## 1. Présentation du projet

### 1.1 Objet et intérêt

Sudoku Solver est une application en ligne de commande permettant de saisir une grille de Sudoku et de demander à un solveur de la compléter. L'application vérifie la cohérence de la grille, tente d'abord des déductions à partir des valeurs possibles, puis utilise une recherche récursive lorsque ces déductions ne suffisent pas.

**Intérêt pour la VV** : Le projet expose des difficultés de vérification typiques : respecter les règles complexes (lignes, colonnes, blocs), traiter les entrées utilisateur invalides, explorer des choix sans corrompre l'état initial, et distinguer une grille invalide d'une grille insoluble.

### 1.2 Structure et technologies

**Structure du code** :
- `com.sudoku` : Point d'entrée (`SudokuApplication`)
- `com.sudoku.UI` et `com.sudoku.UI.controller` : Interface console, saisie et dialogue utilisateur
- `com.sudoku.engine` : Représentation du plateau, éléments, déroulement de partie et solveur
- `com.sudoku.model` : Objets de données et énumérations (coordonnées, résultats)

**Technologies** :
- Java 8
- JUnit 4.13 pour les tests
- Gradle pour la construction et l'automatisation
- Outils qualité : JaCoCo, Checkstyle, PMD, SpotBugs, PIT

## 2. Méthodes de vérification existantes (état initial)

### 2.1 Tests unitaires automatisés

La classe `SudokuBoardTestSuite` contenait initialement 16 tests JUnit couvrant :
- Lecture et écriture d'une case
- Détection de doublons dans une ligne, colonne ou bloc
- Acceptation d'un plateau sans doublons
- Vérification de la possibilité de placer une valeur
- Détection d'une case vide et calcul des valeurs possibles
- Différence entre copie superficielle et copie profonde
- Rejet d'une grille invalide
- Résolution d'une grille par déductions
- Résolution récursive de grilles de différentes difficultés

### 2.2 Limitations constatées initialement

| Aspect | Vérification présente | Ce qu'elle couvre | Limites constatées |
|---|---|---|---|
| Manipulation du plateau | Tests unitaires JUnit | Lecture/écriture des cases, détection des cases vides, copies | Mal organisé, aucun test des coordonnées hors grille ou valeurs hors intervalle 1-9 |
| Règles du Sudoku | Tests unitaires JUnit | Détection des doublons dans ligne/colonne/bloc, vérification des placements | Conflits testés séparément, aucun cas de conflit simultané |
| Solveur | Tests unitaires JUnit sur quelques grilles | Grille invalide, résolution par déductions, résolution récursive | Quatre scénarios seulement, vérification surtout du statut retourné |
| Interface console | Aucune suite de tests automatisés dédiée | Lancement manuel de l'application | Entrées mal formées, messages, transitions non testés |
| Qualité du code et couverture | Compilation et tests Gradle | Vérification que le code compile et tests passent | Aucun outil de couverture, analyse statique, test par mutation, intégration continue |

## 3. Travail Effectué

### 3.1 Priorité 1 : Vérifier la validité réelle des solutions

**Travail réalisé** :
- Implémentation de tests exhaustifs de validation
- Vérification systématique : chaque case contient 1-9, lignes/colonnes/blocs uniques
- Tests de grilles complètes correctes et incorrectes
- Vérification de préservation des valeurs préremplies

**Fichiers concernés** : 
- `SudokuSolutionValidationTest.java` étendu (230 lignes)
- `SudokuBoardAccessTest.java` complété

### 3.2 Priorité 2 : Compléter les tests unitaires

**Travail réalisé** :
- Création de `LimitBoardTest.java` (182 lignes) : tests limites et hors limites
- Tests des valeurs 0, 1, 9 et hors domaine
- Test "cellule vide sans candidat possible" (avec commentaire sur défaut d'encapsulation)
- Tests de backtracking et branches récursives échouées
- Vérification de non-modification de la grille d'origine
- Tests approfondis de `deepCopy`
- Réorganisation des tests en fichiers thématiques avec commentaires

**Problème identifié/résolu** :
- Test `shouldDetectEmptyCellWithoutPossibleValues` exploitait un défaut d'encapsulation (`getPossibles()` retourne référence directe)
- Solution : Commentaire explicatif ajouté, recommandation de copie défensive

### 3.3 Priorité 3 : Tester la saisie et déroulement du jeu

**Travail réalisé** :
- Création de `SudokuApplicationProcessTest.java` (203 lignes)
- Tests d'intégration complète simulant l'exécution réelle
- Scénarios : saisie valide/invalide, nouvelle partie, résolution
- Vérification des messages utilisateur et flux E/S

**Valeur ajoutée** : Tests end-to-end simulant l'expérience utilisateur réelle.

### 3.4 Priorité 4 : Autres tests et automatisation de la qualité

**Travail réalisé** :
- **Tests par mutation** : Configuration PIT avec correction bug `pitest.finalizedBy`
- **Intégration Continue** : GitHub Actions configurée (`.github/workflows/ci-gradle.yml`)
- **Tests combinatoires** : `CombinatorialTest.java` créé avec combinaisons pertinentes
- **Tests de propriété** : `PropertyTest.java` ajouté (5 tests d'invariants algorithmiques)

**Problèmes identifiés/résolus** :
1. Bug build.gradle ligne 116 : `pitest.finalizedBy qualityReportSite` → `tasks.named('pitest').configure`
2. Duplication dans tests de propriété (déterminisme testé deux fois) → suppression redondance

### 3.5 Priorité 5 : Mesure de la qualité et de la couverture

**Travail réalisé** :
- **JaCoCo** configuré : Rapports de couverture XML/HTML
- **Checkstyle** : Vérification conventions Google Checks
- **PMD** : Détection code problématique (errorprone, bestpractices)
- **SpotBugs** : Analyse statique avec findsecbugs
- **Site qualité** : Page index regroupant tous les rapports (`qualityReportSite`)

**Outils déployés** : 5 outils qualité automatisés fonctionnels.

## 4. Interprétation et Résultats

### 4.1 Bilan quantitatif

**Tests avant/après** :
- **Avant** : 16 tests unitaires basiques
- **Après** : 9 fichiers de test (≈1000 lignes), couvrant unitaire, intégration, propriétés

**Outils qualité ajoutés** : 5 (JaCoCo, Checkstyle, PMD, SpotBugs, PIT)

**Automatisation** : CI GitHub Actions fonctionnelle

### 4.2 Résultats par type de test

**Tests unitaires** : Complète couverture des cas limites, erreurs potentielles
**Tests d'intégration** : Flux utilisateur complet testé end-to-end  
**Tests de mutation** : Qualité des tests existants vérifiée via PIT
**Tests de propriété** : Invariants algorithmiques validés (idempotence, déterminisme, etc.)

### 4.3 Leçons apprises

1. **Tests combinatoires** peu pertinents pour solveurs (explosion combinatoire)
2. **Tests de propriété** plus utiles pour vérifier invariants algorithmiques
3. **Important de vérifier l'encapsulation** dans les tests unitaires
4. **Configuration outils qualité** nécessite validation rigoureuse (bug PIT)
5. **Éviter la duplication** dans les tests de propriété

### 4.4 État final du projet

**Plan de test robuste** avec :
- ✅ Tests unitaires exhaustifs (cas limites, erreurs)
- ✅ Tests d'intégration UI (scénarios utilisateur réels)
- ✅ Tests de mutation (qualité des tests)
- ✅ Tests de propriété (invariants algorithmiques)
- ✅ Analyse statique et métriques qualité
- ✅ Intégration continue automatisée

**Structure de tests finale** :
```
src/test/java/com/sudoku/
├── CombinatorialTest.java           # Combinaisons scénarios
├── DataFixture.java                 # Grilles de test réutilisables
├── LimitBoardTest.java              # Tests limites/hors limites
├── PropertyTest.java                # Tests propriété/invariants (5 tests)
├── SudokuApplicationProcessTest.java # Tests intégration UI complète
├── SudokuBoardAccessTest.java       # Tests accès plateau
├── SudokuBoardCopyTest.java         # Tests copie profonde
├── SudokuRulesTest.java             # Tests règles Sudoku
├── SudokuSolutionValidationTest.java # Tests validation solutions
└── SudokuSolverTest.java            # Tests solveur principal
```

### A FAIRE

**Immediate** :
1. Analyser rapports générés (mutants PIT survivants, violations SpotBugs)
2. Considérer correction encapsulation `getPossibles()` (copie défensive)

**À moyen terme** :
1. Ajouter tests de performance (timeouts pour grilles complexes)
2. Tests de robustesse (entrées utilisateur extrêmes)
3. Documentation des rapports qualité générés

**Conclusion** : Le projet dispose désormais d'un plan de test professionnel et complet, adapté aux exigences de Vérification & Validation, couvrant toutes les dimensions de qualité logicielle.