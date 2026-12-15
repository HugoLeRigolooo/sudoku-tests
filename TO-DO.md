## 3. Propositions pour étendre la vérification

Légende : [x] réalisé ; [ ] à réaliser ou à compléter.

### 3.1 Priorité 1 : vérifier la validité réelle des solutions

Validation des grilles :

- [x] Vérifier que chaque case contient une valeur de 1 à 9.
- [x] Vérifier que chaque ligne contient exactement une fois les valeurs de 1 à 9.
- [x] Vérifier que chaque colonne contient exactement une fois les valeurs de 1 à 9.
- [x] Vérifier que chaque bloc 3 × 3 contient exactement une fois les valeurs de 1 à 9.
- [x] Vérifier que chaque valeur préremplie est identique à celle de la grille d’entrée.

- [x] Tester une grille déjà complète et correcte.
- [x] Tester une grille complète mais incorrecte.

### 3.2 Priorité 2 : compléter les tests unitaires déjà présents et organisation des tests

Compléter les tests du plateau et du solveur avec des cas ciblés :

- [x] Tester les coordonnées minimales et maximales, puis les coordonnées hors plateau.
- [x] Tester les valeurs 0, 1, 9 et les valeurs hors domaine.
- [ ] Tester une cellule vide sans valeur candidate possible.
- [x] Tester une branche récursive qui échoue avant de trouver une autre branche valide.
- [x] Vérifier l’absence de modification de la grille d’origine pendant la recherche.
- [x] Tester le comportement de `deepCopy` pour les cases et leurs listes de candidats.
- [x] Organiser les tests dans différents fichiers par grande catégorie et les sous-organiser avec des commentaires.

### 3.3 Priorité 3 : tester la saisie et le déroulement du jeu

La lecture directe depuis un scanner partagé et l’affichage statique rendent les tests de l’interface plus difficiles. Une évolution simple serait d’injecter les sources d’entrée et de sortie (par exemple un `Scanner` et un `PrintStream`) dans les contrôleurs. Les tests pourraient alors simuler les séquences saisies sans intervention humaine.

- [ ] Injecter les sources d’entrée et de sortie dans les contrôleurs pour permettre de simuler les saisies et les affichages.

Cas de test suggérés :

- [ ] Tester la saisie d’une coordonnée valide et d’une valeur nulle pour effacer une case.
- [ ] Tester une ligne trop courte ou trop longue, des caractères non numériques, puis une saisie valide.
- [ ] Tester le choix de résolution, la sortie de partie et une réponse de confirmation invalide.
- [ ] Tester un scénario complet qui saisit une grille puis vérifie le résultat et les principaux messages.
- [ ] Tester les décisions « nouvelle partie » et « quitter » avec des valeurs nulles ou aléatoires.

### 3.4 Priorité 4 : Autres tests et automatisation de la qualité

- [x] **Test par mutation avec PIT** : modifier artificiellement des conditions ou opérations pour vérifier que les tests échouent lorsqu’un défaut est introduit. Un mutant survivant peut révéler une assertion manquante.
- [x] **Test d’intégration continue** : configurer GitHub Actions pour lancer `gradlew test` à chaque pull request et vérifier la création du JAR, avec un JDK 17 ou supérieur.
- [ ] **Tests combinatoires** : tester toutes les combinaisons des paramètres.


### 3.5 Priorité 5 : Mesure de la qualité et de la couverture des tests

- [ ] **Code coverage** : mesurer la couverture selon la formule 100 × nombre de lignes exécutées / nombre total de lignes.
- [ ] **Couverture de code avec JaCoCo (en bonus)** : utiliser JaCoCo pour produire un rapport indiquant les lignes et les branches exécutées par les tests. Analyser le solveur et les décisions récursives, ainsi que la validation du plateau et la saisie.
- [ ] **Analyse statique (en bonus)** : utiliser un outil comme SpotBugs pour rechercher des constructions susceptibles de provoquer des erreurs.

=> ./gradlew --continue check pitest