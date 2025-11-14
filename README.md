# TP Othello 

## Membres du binôme
- Anseur Bilal
- Leblanc Zachari

## Description du TP et objectifs
Ce TP vise à implémentet le jeu Othello en java avec la POO:

Dans ce TP, nous disposons de plusieurs classes permettant de représenter le jeu othello. Les classes fournies sont les suivantes : Board, OthelloGame ,Player ,Pawn ,Position et OthelloGameMain (la classe principale)
les classes input : Input et InputMain
l'exception : InvalidPositionException

Dans un autre dossier, nous disposons des classes de test pour ces mêmes classes.
L’objectif de ce TP est de réussir à jouer au jeu othello en console.

## Fonctionnalités et état du projet
- **Fonctionnalités principales** : Jouer au jeu othello pour deux joueurs
- **Limites** : Les limites du jeu seront les cases qui ne sont pas dans le plateau et qui lanceront l'exception InvalidPositionException

- **Fonctionnalités supplémentaires** : Aucune

## Structure du projet
Le projet est organisé selon la structure suivante :

```sh
.
├── othello.jar
├── README.md
├── classes
│   └── othello
│       ├── Board.class
│       ├── InvalidPositionException.class
│       ├── OthelloGame.class
│       ├── OthelloGameMain.class
│       ├── Player.class
│       └── util
│           ├── Color.class
│           ├── Input.class
│           ├── Pawn.class
│           └── Position.class
├── src
│   └── othello
│       ├── Board.java
│       ├── InvalidPositionException.java
│       ├── OthelloGame.java
│       ├── OthelloGameMain.java
│       ├── Player.java
│       └── util
│           ├── Color.java
│           ├── Input.java
│           ├── InputMain.java
│           ├── Pawn.java
│           └── Position.java
└── test
    └── othello
        ├── BoardTest.java
        ├── OthelloGameTest.java
        ├── PlayerTest.java
        └── util
            ├── PawnTest.java
            └── PositionTest.java
```

## Instructions de compilation et d'exécution

### Génération de la documentation
Pour générer la documentation Javadoc, exécutez :

```sh
.../tp-othello$ javadoc -sourcepath src -subpackages othello -d docs
```

### Compilations
Pour compiler les sources du projet, exécutez :
```sh
.../tp-othello$ javac -sourcepath src src/othello/*.java -d classes
```

Pour compiler tout les fichiers de test, utilisez la commande :
```sh
 .../tp-othello$ javac -classpath junit-console.jar:classes test/othello/*.java
```

### Exécutions

Pour éxécuter le programme :
```sh
.../tp-othello$ java -classpath classes othello.OthelloGameMain
```

Pour éxécuter les tests : 
```sh
.../tp-othello$ java -jar junit-console.jar -classpath test:classes -select-class othello.ClassedeTest
```
ou
```sh
 .../tp-othello$ java -jar junit-console.jar -classpath test:classes -scan-classpath
```

#### Fichier exécutable
Pour créer le fichier exécutable:
```sh
.../tp-othello$ jar cvfe othello.jar othello.OthelloGameMain -C classes othello
```
Pour éxécuter le jar :
```sh
.../tp-othello$ java -jar othello.jar

```

#### Résultat des tests:

```sh
╷
├─ JUnit Jupiter ✔
│  ├─ OthelloGameTest ✔
│  │  ├─ testEncadrement() ✔
│  │  ├─ testPlayAtPosition() ✔
│  │  ├─ isEmptyTest() ✔
│  │  ├─ testCanPlay() ✔
│  │  ├─ encadrementTestPawnNotNull() ✔
│  │  ├─ testIsValidPosition() ✔
│  │  └─ testIsFinished() ✔
│  ├─ PlayerTest ✔
│  │  ├─ getNameTest() ✔
│  │  └─ getColorTest() ✔
│  └─ BoardTest ✔
│     ├─ getPanwAtNull() ✔
│     ├─ isFullTest() ✔
│     └─ getPawnAtTest() ✔
├─ JUnit Vintage ✔
└─ JUnit Platform Suite ✔

```
### Règle et utilisation

Le joueur doit poser un pion de sa couleur sur une case vide du plateau, 
adjacente à au moins un pion adverse. Pour que la pose soit valide,
il est également nécessaire qu’il encadre un ou plusieurs pions 
adverses entre ce pion posé et un autre pion à sa couleur, déjà placé
sur le plateau.

Il est possible d'encadrer un pions dans huit directions.

Dans ce programme les x représentent les cases verticales,
les y les cases horizontales.

### Exemples d'utilisations 

```sh
Joueur 1 entrez votre nom: 
Bilal
Joueur 2 entrez votre nom: 
Zachari
  1 2 3 4 5 6 7 8 
1 - - - - - - - - 
2 - - - - - - - - 
3 - - - - - - - - 
4 - - - W B - - - 
5 - - - B W - - - 
6 - - - - - - - - 
7 - - - - - - - - 
8 - - - - - - - - 
Bilal joue.
Saisir une valeur en x entre 1 et 8
Saisir une valeur en x entre 1 et 8
6
Saisir une valeur en y entre 1 et 8
5
  1 2 3 4 5 6 7 8 
1 - - - - - - - - 
2 - - - - - - - - 
3 - - - - - - - - 
4 - - - W B - - - 
5 - - - B B - - - 
6 - - - - B - - - 
7 - - - - - - - - 
8 - - - - - - - - 
Zachari joue.
Saisir une valeur en x entre 1 et 8
6
Saisir une valeur en y entre 1 et 8
6
 1 2 3 4 5 6 7 8 
1 - - - - - - - - 
2 - - - - - - - - 
3 - - - - - - - - 
4 - - - W B - - - 
5 - - - B W - - - 
6 - - - - B W - - 
7 - - - - - - - - 
8 - - - - - - - - 
Bilal joue.
Saisir une valeur en x entre 1 et 8
3
Saisir une valeur en y entre 1 et 8
3
InvalidPositionException : Position invalide
```


