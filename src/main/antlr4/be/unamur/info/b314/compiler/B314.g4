grammar B314;

import B314Words;

//Program (cf https://forge.info.unamur.be/scm/index.html#contentPanel;4jQ9W4lJV7;null;src/main/antlr4/be/unamur/info/demo/compiler/DEMO.g4;content)

b314 : b314Strategy #Strategy
| b314World         #World
;

b314World : DECLARE AND RETAIN (varDecl SEMICOLON | fctDecl)* (instruction)* clauseDefault
;

b314Strategy  : DECLARE AND RETAIN (varDecl SEMICOLON | fctDecl | impDecl)* WHEN YOUR TURN (clauseWhen)*clauseDefault
;

clauseDefault : BY DEFAULT instrBloc;

clauseWhen : WHEN exprD instrBloc ;

instrBloc:
(DECLARE LOCAL (varDecl SEMICOLON)+)?
DO (instruction)+ DONE
;

statement : conditionalStmt     #NameOfconditionalStmt
| varDecl   #Var
| fctDecl   #Fct
| fileDecl #File
| instruction #Instr
| action #Act
;
conditionalStmt : IF exprD THEN statement+ (ELSE statement*)? DONE;

type : scalar #NameOfScalar
| array       #NameOfArray
;
scalar : primitive
;

primitive: BOOLEAN #Bool
| INTEGER   #Int
| SQUARE    #NameOfSquare
;

array : scalar LBRACKET NUMBER (COMMA NUMBER)? RBRACKET;
//[3, 4, 3, 2]
//[12, 51, 13 ,555]
varDecl : ID AS type;

// exprD A faire pour les alternatives of the rules #...
exprD : (exprEnt
| exprCase
| exprG
| ID (LBRACKET exprD (COMMA exprD)*)? RBRACKET
| LPAREN exprD RPAREN
| exprBool )
((operation | operator) exprD)? //
;

exprEnt : NUMBER #Num
| LATITUDE #NameOfLatitude
| LONGITUDE #NameOfLongitude
| GRID SIZE #NameOfGridSize
| (usable | AMMO) COUNT #NameOfAmmoOrUsableCount
| LIFE #NameOfLife
;

operation: PLUS #NameOfPlus
| MINUS #NameOfMinus
| MULTI #NameOfMulti
| DIVISION #NameOfDivion
| MODULO #NameOfModulo
;

operator: AND #NameOfAnd
| OR #NameOfOr
| LESSTHAN  #NameOfLessthan
| GREATERTHAN #NameOfgreaterthan
| ASSIGN #NameOfAssign
;

exprBool : TRUE #NameOfTrue
| FALSE #NameOfFalse
| ENNEMI IS ( Direction) #NameOfEnnemiIsDirection
| GRAAL IS ( Direction) #NameOfGraalIsDirection
| NOT exprD #NameOfNotExprD
;

exprCase : content #NameOfContent
| NEARBY LBRACKET exprD COMMA exprD RBRACKET #NameOfExprCase
;

content: Case #NameOfCase
| ZOMBIE #NameOfZombie
| PLAYER #NameOfPlayer
| ENNEMI #NameOfEnnemi
| AMMO #NameOfAmmo
| usable #NameOfUsable
;

//sur le case les labels ne fonctionne pas ...
Case : DIRT
| ROCK
| VINES
;

exprG : ID #NameOfID
| ID LBRACKET exprD(COMMA exprD)? RBRACKET #NameOfExprG
;

instruction : NOINSTR #NameOfNoInstr
| IF exprD THEN instruction+ end_if #NameOfIF
| WHILE exprD DO instruction+ DONE #NameOfWhile
| SET exprG TO exprD #NameOfSet
| COMPUTE exprD #NameOfCompute
| NEXT action #NameOfNext
;

end_if : ELSE instruction+ DONE  #NameOfElseInstructionDone
| DONE  #NameOfDone
;
action : MOVE ( Direction) #NameOfMoveDirection
| SHOOT (Direction) #NameOfShootDirection
| USE (usable) #NameOfUseUsable
| DO NOTHING #NameOfDoNothing
;

usable:  MAP #NameOfMap
| RADIO #NameOfRadio
| FRUITS #NameOfFruits
| SODA #NameOfSoda
;

//idem les labels ne fonctionne pas ici ...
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
