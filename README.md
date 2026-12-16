# Compilateur B314

Compilateur pour **B314**, un petit langage impératif qui sert à programmer la stratégie d'un joueur dans un jeu d'arène au tour par tour. Le compilateur lit un programme `.b314`, vérifie sa syntaxe et ses types, puis le traduit en **P-code**, exécutable sur une machine à pile.

Projet réalisé par le groupe 10 en 2017-2018, dans le cadre du cours **IHDCB332 – Compilateurs** de l'Université de Namur (UNamur).

## Le langage B314

Un programme B314 est de l'un de ces trois types :

- **Stratégie** : le comportement d'un joueur. À chaque tour, les clauses `when` sont évaluées. La première vraie choisit l'action, sinon on passe à `by default`.
- **Monde** : la description de l'arène (`arena as square[x, y]`) et son remplissage initial.
- **Fichier d'import** : des déclarations (variables, fonctions) qu'on peut réutiliser.

Ce que le langage permet :

- des types `integer`, `boolean` et `square`, et des tableaux à une ou deux dimensions ;
- des variables globales (`declare and retain`) et locales (`declare local`) ;
- des fonctions et procédures, récursives ou non ;
- les instructions `set … to …`, `if … then … else … done`, `while … do … done` et `compute` ;
- des actions de jeu : `next move north|south|east|west`, `next shoot …`, `next use soda|fruits|map|radio`, `next do nothing` ;
- des valeurs fournies par l'environnement : `life`, `latitude`, `longitude`, `nearby[x, y]`…

### Exemple de stratégie

```
/* Comments are between delimiters */
declare and retain
    x as integer ;
    b as boolean ;
when your turn
    when x > 5 and life < 2 do
        next use soda
    done
by default do
    set x to x + 1
    next move west
done
```

### Exemple avec une fonction récursive

```
declare and retain
    fact as function(n as integer):integer
    do
        if n < 2 then
            set n to n
        else
            set n to n*fact(n-1)
        done
        return n
    done
when your turn
by default
declare local
    var as integer;
do
    set var to fact(4)
done
```

## Architecture

Les étapes de la compilation :

```
fichier .b314 ──► Lexer / Parser (ANTLR 4) ──► arbre syntaxique
                                                  │
                          TypeVisitor ◄───────────┘   vérification des types, table des symboles
                                │
                          PCodeVisitor ──► fichier P-code
```

| Emplacement | Rôle |
|---|---|
| `src/main/antlr4/.../B314.g4` | Grammaire ANTLR du langage |
| `src/main/antlr4/imports/B314Words.g4` | Mots-clés et lexèmes |
| `main/Main.java` | Point d'entrée en ligne de commande, qui enchaîne les étapes |
| `main/TypeVisitor.java` | Analyse sémantique : portées, déclarations, types |
| `main/PCodeVisitor.java` | Génération du P-code |
| `models/` | Table des symboles (`Global`, `Scope`), types, pile |
| `utilities/` | Écriture du P-code, opérateurs, utilitaires de typage |

## Construire et utiliser

Prérequis : **Java 8** et **Maven 3**.

```bash
# Compiler et produire un JAR autonome (avec ses dépendances)
mvn clean package

# Compiler un programme B314 en P-code
java -jar target/b314-compiler-0.0.1-SNAPSHOT-jar-with-dependencies.jar -i programme.b314 -o programme.pcode
```

| Option | Description |
|---|---|
| `-i <fichier>` | Fichier source B314 (obligatoire) |
| `-o <fichier>` | Fichier P-code à produire (obligatoire) |
| `-h` | Afficher l'aide |

## Tests

Il y a environ 180 tests JUnit, en deux familles :

- **Syntaxe** (`src/test/resources/syntax/`) : pour chaque construction du langage, des programmes `ok/` qui doivent compiler et des programmes `ko/` qui doivent être rejetés.
- **Sémantique** (`src/test/resources/semantics/`) : des programmes compilés puis exécutés par un interpréteur P-code fourni par le cours (versions Linux, macOS et Windows dans `src/test/resources/`). On compare ensuite le résultat à la valeur attendue.

```bash
mvn test
```

Les classes de test sont générées à partir des fichiers d'exemple par les scripts `create_syntax_junits.py` et `create_semantics_junits.py`.

## Technologies

Java 8 · ANTLR 4.6 · Maven · JUnit 4 · Apache Commons CLI · Guava · Log4j 2 / SLF4J

## Auteurs

Groupe 10 du cours IHDCB332 (UNamur, 2017-2018), dont Tom Magis, Giovanni Puzzo et Carlos Ruiz Sanchez.

## Licence

Distribué sous licence Apache 2.0 : voir [LICENSE](LICENSE).
