grammar B314;

import B314Words;

//Program (cf https://forge.info.unamur.be/scm/index.html#contentPanel;4jQ9W4lJV7;null;src/main/antlr4/be/unamur/info/demo/compiler/DEMO.g4;content)

b314 : b314Strategy | b314World;

b314World : DECLARE AND RETAIN (varDecl SEMICOLON | fctDecl)* (instruction)* clauseDefault
;

b314Strategy  : DECLARE AND RETAIN (varDecl SEMICOLON | fctDecl | impDecl)* WHEN YOUR TURN (clauseWhen)*clauseDefault
;

clauseDefault : BY DEFAULT instrBloc;

clauseWhen : WHEN exprD instrBloc #When;

instrBloc:
(DECLARE LOCAL (varDecl SEMICOLON)+)?
DO (instruction)+ DONE #BlocWorld
;

statement : conditionalStmt     #ConditStmt
| varDecl   #Var
| fctDecl   #Fct
| fileDecl #File
| instruction #Instr
| action #Act
;
conditionalStmt : IF exprD THEN statement+ (ELSE statement*)? DONE;

type : scalar
| array
;
scalar : primitive
;

primitive: BOOLEAN
| INTEGER
| SQUARE
;

array : scalar LBRACKET NUMBER (COMMA NUMBER)? RBRACKET;
//[3, 4, 3, 2]
//[12, 51, 13 ,555]
varDecl : ID AS type;

exprD : (exprEnt
| exprCase
| exprG
| ID (LBRACKET exprD (COMMA exprD)*)? RBRACKET
| LPAREN exprD RPAREN
| exprBool )
((operation | operator) exprD)? //
;

exprEnt : NUMBER
| LATITUDE
| LONGITUDE
| GRID SIZE
| (usable | AMMO) COUNT
| LIFE
;


operation: PLUS
| MINUS
| MULTI
| DIVISION
| MODULO
;

operator: AND
| OR
| LESSTHAN
| GREATERTHAN
| ASSIGN
;

exprBool : TRUE | FALSE
| ENNEMI IS ( Direction)
| GRAAL IS ( Direction)
| NOT exprD
;

exprCase : content
| NEARBY LBRACKET exprD COMMA exprD RBRACKET
;

content: Case
| ZOMBIE
| PLAYER
| ENNEMI
| AMMO
| usable
;

Case : DIRT
| ROCK
| VINES
;

exprG : ID
| ID LBRACKET exprD(COMMA exprD)? RBRACKET
;

instruction : NOINSTR
| IF exprD THEN instruction+ DONE
| IF exprD THEN instruction+ ELSE instruction+ DONE
| WHILE exprD DO instruction+ DONE
| SET exprG TO exprD
| COMPUTE exprD
| NEXT action
;

action : MOVE ( Direction)
| SHOOT (Direction)
| USE (usable)
| DO NOTHING
;

usable:  MAP
| RADIO
| FRUITS
| SODA
;


Direction: NORTH
| SOUTH
| EAST
| WEST
;

fctDecl : ID AS FUNCTION ((varDecl (COMMA varDecl)*)?) COLON (scalar | VOID )
(DECLARE LOCAL (varDecl SEMICOLON)+) ?
DO (instruction)+ DONE
;

impDecl : IMPORT fileDecl;
fileDecl : FileName EXTENSION;
FileName : LETTER (DIGIT | LETTER)*;
