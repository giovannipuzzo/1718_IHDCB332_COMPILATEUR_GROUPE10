grammar B314;

import B314Words;

//Program (cf https://forge.info.unamur.be/scm/index.html#contentPanel;4jQ9W4lJV7;null;src/main/antlr4/be/unamur/info/demo/compiler/DEMO.g4;content)

b314 : b314Strategy #Strategy
| b314World         #World
| importFile        #Import
;

// declare and retain arena as square[x, x];
b314World : DECLARE AND RETAIN (varDecl SEMICOLON | fctDecl)* declareArena (varDecl SEMICOLON | fctDecl )* (WHEN YOUR TURN)?  BY DEFAULT DO worldInstruction+ DONE EOF
;

declareArena:  ARENA AS SQUARE LBRACKET POSITIVE COMMA POSITIVE RBRACKET SEMICOLON;

importFile: DECLARE AND RETAIN (varDecl SEMICOLON | fctDecl)+ EOF;

worldInstruction:ifInstrWorld
    | whileInstrWorld
    | popWorld
    | setVariable
    | SKIP
;

ifInstr:
 IF exprD THEN instruction+ (casualElse)? DONE;

casualElse:
ELSE instruction+?
;


whileInstr:
WHILE exprD DO instruction+ DONE;

ifInstrWorld:
 IF exprD THEN worldInstruction+ (worldElse)? DONE;

worldElse:
ELSE worldInstruction+
;

whileInstrWorld:
WHILE exprD DO worldInstruction+ DONE;

instruction : NOINSTR
| ifInstr
| whileInstr
| setVariable
| NEXT action
| computeExpr
;

computeExpr:
    COMPUTE exprD;

//set arena[x, y] to rock
popWorld: SET ARENA LBRACKET exprD COMMA exprD RBRACKET TO content #NameOfPopWorld;

setVariable: SET exprG TO exprD #NameOfSet;

b314Strategy  : DECLARE AND RETAIN (varDecl SEMICOLON | fctDecl | impDecl)* WHEN YOUR TURN (clauseWhen)*clauseDefault EOF
;

clauseDefault : BY DEFAULT instrBloc;

clauseWhen : WHEN exprD instrBloc ;

instrBloc:
(DECLARE LOCAL (varDecl SEMICOLON)+)?
DO (instruction)+ DONE
;

type : scalar #NameOfScalar
| array       #NameOfArray
;
scalar : primitive
;

primitive: BOOLEAN #Bool
| INTEGER   #Int
| SQUARE    #NameOfSquare
;

array : scalar LBRACKET POSITIVE (COMMA POSITIVE)? RBRACKET;
//[3, 4, 3, 2]
//[12, 51, 13 ,555]
varDecl : ID AS type;


exprD : (exprEnt
    | exprCase
    | exprG
    | fctCall //Function or Variable, not array
    | LPAREN exprD RPAREN
    | exprBool)((operation | operator) exprD)?
;
fctCall:
ID LPAREN( exprD (COMMA exprD)*)? RPAREN;

exprEnt : (MINUS)? POSITIVE #Num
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
| EQUALS #NameOfEquals
;

exprBool : TRUE #NameOfTrue
| FALSE #NameOfFalse
| ENNEMI IS direction #NameOfEnnemiIsDirection
| GRAAL IS direction #NameOfGraalIsDirection
| NOT exprD #NameOfNotExprD
;

exprCase : content #NameOfContent
| NEARBY LBRACKET exprD COMMA exprD RBRACKET #NameOfExprCase
;

content: rcase #NameOfCase
| ZOMBIE #NameOfZombie
| PLAYER #NameOfPlayer
| ENNEMI #NameOfEnnemi
| AMMO #NameOfAmmo
| usable #NameOfUsable
| GRAAL #NameOfGraal
;

rcase : DIRT #NameOfDirt
| ROCK  #NameOfRock
| VINES #NameOfVines
;

exprG : ID
| ID LBRACKET exprD(COMMA exprD)? RBRACKET
;

action : MOVE direction #NameOfMoveDirection
| SHOOT direction #NameOfShootDirection
| USE usable #NameOfUseUsable
| DO NOTHING #NameOfDoNothing
;

usable:  MAP #NameOfMap
| RADIO #NameOfRadio
| FRUITS #NameOfFruits
| SODA #NameOfSoda
;

direction: NORTH #NameOfNorth
| SOUTH #NameOfSouth
| EAST #NameOfEast
| WEST #NameOfWest
;

varFuncDecl : varDecl
;

fctDecl : ID AS FUNCTION LPAREN (varFuncDecl (COMMA varFuncDecl)*)? RPAREN COLON (scalar | VOID )
(DECLARE LOCAL (varDecl SEMICOLON)+) ?
DO (instruction)+ RETURN (exprD | VOID) DONE
;

impDecl : IMPORT fileDecl;

fileDecl : fileName EXTENSION;

fileName : ID;
