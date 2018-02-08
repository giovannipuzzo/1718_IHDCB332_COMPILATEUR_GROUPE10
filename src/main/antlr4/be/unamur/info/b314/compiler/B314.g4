grammar B314;

import B314Words;

program : DECLARE AND RETAIN (VarDecl SEMICOLON | FctDecl)* (Instruction)* ClauseDefault
        |DECLARE AND RETAIN (VarDecl SEMICOLON | FctDecl | ImpDecl)* WHEN YOUR TURN (ClauseWhen)*ClauseDefault
        ;

ClauseDefault : BY DEFAULT
(DECLARE LOCAL (VarDecl SEMICOLON)+)?
DO (Instruction)+ DONE;

ClauseWhen : WHEN ExprD
(DECLARE LOCAL (VarDecl SEMICOLON)+)?
DO (Instruction)+ DONE;


Statement : ConditionalStmt | VarDecl | FctDecl | FileDecl | Instruction | Action
;
ConditionalStmt : IF ExprD THEN Statement+ (ELSE Statement*)? DONE;

Type : Scalar | Array
;
Scalar : Primitive
;

Primitive: BOOLEAN | INTEGER | SQUARE;

Array : Scalar[(DIGIT)+ (COMMA (DIGIT)+)?];

VarDecl : ID AS Type;

ExprD : ExprEnt | ExprBool | ExprCase | ExprG | ID (LBRACKET ExprD (COMMA ExprD)*)? RBRACKET | LPAREN ExprD RPAREN
;

ExprEnt : Entier
| LATITUDE | LONGITUDE | GRID SIZE
| (Usable | AMMO) COUNT
| LIFE
| ExprD PLUS ExprD
| ExprD MINUS ExprD
| ExprD MULTI ExprD | ExprD DIVISION ExprD | ExprD MODULO ExprD
;

ExprBool : TRUE | FALSE
| ENNEMI IS ( Direction)
| GRAAL IS ( Direction)
| ExprD AND ExprD
| ExprD OR ExprD
| NOT ExprD
| ExprD LESSTHAN ExprD
| ExprD GREATERTHAN ExprD
| ExprD ASSIGN ExprD
;

ExprCase : Content
| NEARBY LBRACKET ExprD COMMA ExprD RBRACKET
;

Content: Case | ZOMBIE | PLAYER | ENNEMI | AMMO | Usable;

Case : DIRT | ROCK | VINES ;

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

Usable:  MAP | RADIO | FRUITS | SODA;


Direction: NORTH | SOUTH | EAST | WEST;

FctDecl : ID AS FUNCTION ((VarDecl (COMMA VarDecl)*)?) COLON (Scalar | VOID )
(DECLARE LOCAL (VarDecl SEMICOLON)+) ?
DO (Instruction)+ DONE
;

ImpDecl : IMPORT FileDecl;
FileDecl : FileName EXTENSION;
FileName : LETTER (DIGIT | LETTER)*;

root: ID;