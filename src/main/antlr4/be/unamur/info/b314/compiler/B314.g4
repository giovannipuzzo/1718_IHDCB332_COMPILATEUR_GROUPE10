grammar B314;

import B314Words;

program : 'declare and retain' (VarDecl; | FctDecl)* (Instruction)* ClauseDefault
        | 'declare and retain' (VarDecl; | FctDecl | ImpDecl)* 'when your turn' (ClauseWhen)*ClauseDefault
        ;

ClauseDefault : 'by default'
('declare local' (VarDecl;)+)?
'do' (Instruction)+ 'done';

ClauseWhen : 'when' ExprD
('declare local' (VarDecl;)+)?
'do' (Instruction)+ 'done';

ClauseDefault : 'by default'
('declare local' (VarDecl;)+)?
'do' (Instruction)+ 'done';

Statement : conditionalStmt | VarDecl | FctDecl | FileDecl | Instruction | Action
;
ConditionalStmt : 'if' expression 'then' statement+ ('else' statement*)? 'done';

Type : Scalar | Array
;
Scalar : boolean | integer | square
;
Array : Scalar[(DIGIT)+ (,(DIGIT)+)?];

VarDecl : ID AS Type;

ExprD : ExprEnt | ExprBool | ExprCase | ExprG | Id((ExprD (,ExprD)*)?) | (ExprD)
;

ExprEnt : Entier
| latitude | longitude | grid size
| (map | radio | ammo | fruits | soda) count
| life
| ExprD PLUS ExprD
| ExprD MINUS ExprD
| ExprD MULTI ExprD | ExprD DIVISION ExprD | ExprD MODULO ExprD
;

ExprBool : true | false
| ennemi IS ( north | south | east | west)
| graal IS ( north | south | east | west)
| ExprD AND ExprD
| ExprD OR ExprD
| NOT ExprD
| ExprD LESSTHAN ExprD
| ExprD GREATERTHAN ExprD
| ExprD ASSIGN ExprD
;

ExprCase : dirt | rock | vines | zombie | player | ennemi | map | radio | ammo | fruits | soda
| nearby[ExprD,ExprD]
;

ExprG : ID
| ID[ExprD(,ExprD)?]
;

Instruction : skip
| 'if' ExprD 'then' Instruction+ 'done'
| 'if' ExprD 'then' Instruction+ 'else' Instruction+ 'done'
| 'while' ExprD 'do' Instruction+ 'done'
| 'set' ExprG 'to' ExprD
| 'compute' ExprD
| 'next' Action
;

Action : 'move' ( north | south | east | west)
| 'shoot' ( north | south | east | west)
| 'use' ( map | radio | fruits | soda)
| 'do' nothing
;

FctDecl : ID 'as function' ((VarDecl (,VarDecl)*)?): (Scalar | void)
('declare local' (VarDecl;)+) ?
'do' (Instruction)+ 'done'
;

ImpDecl : 'import' FileDecl;
FileDecl : FileName.wld;
FileName : LETTER (DIGIT | LETTER)*;

root: ID;