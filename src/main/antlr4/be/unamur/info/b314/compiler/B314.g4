grammar B314;

import B314Words;

//Program (cf https://forge.info.unamur.be/scm/index.html#contentPanel;4jQ9W4lJV7;null;src/main/antlr4/be/unamur/info/demo/compiler/DEMO.g4;content)

b314 : B314Strategy | B314World;

B314World : DECLARE AND RETAIN (VarDecl SEMICOLON | FctDecl)* (Instruction)* ClauseDefault
;

B314Strategy  : DECLARE AND RETAIN (VarDecl SEMICOLON | FctDecl | ImpDecl)* WHEN YOUR TURN (ClauseWhen)*ClauseDefault
;

ClauseDefault : BY DEFAULT
InstrBloc;

ClauseWhen : WHEN ExprD
InstrBloc;

InstrBloc:
(DECLARE LOCAL (VarDecl SEMICOLON)+)?
DO (Instruction)+ DONE;




Statement : ConditionalStmt
| VarDecl
| FctDecl
| FileDecl
| Instruction
| Action
;
ConditionalStmt : IF ExprD THEN Statement+ (ELSE Statement*)? DONE;

Type : Scalar
| Array
;
Scalar : Primitive
;

Primitive: BOOLEAN
| INTEGER
| SQUARE
;

Array : Scalar LBRACKET(DIGIT)+ (COMMA (DIGIT)+)? RBRACKET;

VarDecl : ID AS Type;

ExprD : (ExprEnt
| ExprCase
| ExprG
| ID (LBRACKET ExprD (COMMA ExprD)*)? RBRACKET
| LPAREN ExprD RPAREN
| ExprBool )
((Operation | Operator) ExprD)? //
;

ExprEnt : Entier
| LATITUDE
| LONGITUDE
| GRID SIZE
| (Usable | AMMO) COUNT
| LIFE
;


Operation: PLUS
| MINUS
| MULTI
| DIVISION
| MODULO
;

Operator: AND
| OR
| LESSTHAN
| GREATERTHAN
| ASSIGN
;

ExprBool : TRUE | FALSE
| ENNEMI IS ( Direction)
| GRAAL IS ( Direction)
| NOT ExprD
;

ExprCase : Content
| NEARBY LBRACKET ExprD COMMA ExprD RBRACKET
;

Content: Case
| ZOMBIE
| PLAYER
| ENNEMI
| AMMO
| Usable
;

Case : DIRT
| ROCK
| VINES
;

ExprG : ID
| ID LBRACKET ExprD(COMMA ExprD)? RBRACKET
;

Instruction : NOINSTR
| IF ExprD THEN Instruction+ DONE
| IF ExprD THEN Instruction+ ELSE Instruction+ DONE
| WHILE ExprD DO Instruction+ DONE
| SET ExprG TO ExprD
| COMPUTE ExprD
| NEXT Action
;

Action : MOVE ( Direction)
| SHOOT (Direction)
| USE (Usable)
| DO NOTHING
;

Usable:  MAP
| RADIO
| FRUITS
| SODA
;


Direction: NORTH
| SOUTH
| EAST
| WEST
;

FctDecl : ID AS FUNCTION ((VarDecl (COMMA VarDecl)*)?) COLON (Scalar | VOID )
(DECLARE LOCAL (VarDecl SEMICOLON)+) ?
DO (Instruction)+ DONE
;

ImpDecl : IMPORT FileDecl;
FileDecl : FileName EXTENSION;
FileName : LETTER (DIGIT | LETTER)*;
