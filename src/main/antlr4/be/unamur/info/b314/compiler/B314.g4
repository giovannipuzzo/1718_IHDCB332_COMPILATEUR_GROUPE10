grammar B314;

import B314Words;

program : 'declare and retain' (VarDecl; | FctDecl)* (Instruction)* ClauseDefault

ClauseDefault : 'by default'
('declare local' (VarDecl;)+) ?
'do' (Instruction)+ 'done'

Program : 'declare and retain' (VarDecl; | FctDecl | ImpDecl)* 'when your turn' (ClauseWhen)*ClauseDefault

ClauseWhen : 'when' ExprD
('declare local' (VarDecl;)+) ?
'do' (Instruction)+ 'done'

ClauseDefault : 'by default'
('declare local' (VarDecl;)+) ?
'do' (Instruction)+ 'done'

Statement : conditionalStmt |

ConditionalStmt : 'if' expression 'then' statement+ ('else' statement*)? 'done'

Entier : (-)? (Chiffre)+
Chiffre : [0-9]

Id : Lettre (Chiffre | Lettre)*
Lettre :[A-Za-z]

Type : Scalar | Array
Scalar : boolean | integer | square
Array : Scalar[(Chiffre)+ (,(Chiffre)+)?]

VarDecl : Id 'as' Type

ExprD : ExprEnt | ExprBool | ExprCase | ExprG | Id((ExprD (,ExprD)*)?) | (ExprD)

ExprEnt : Entier
| latitude | longitude | grid size
| (map | radio | ammo | fruits | soda) count
| life
| ExprD+ExprD
| ExprD-ExprD
| ExprD*ExprD | ExprD/ExprD | ExprD%ExprD

ExprBool : true | false
| ennemi 'is' ( north | south | east | west)
| graal 'is' ( north | south | east | west)
| ExprD 'and' ExprD
| ExprD 'or' ExprD
| 'not' ExprD
| ExprD '<' ExprD
| ExprD '>' ExprD
| ExprD '=' ExprD

ExprCase : dirt | rock | vines | zombie | player | ennemi | map | radio | ammo | fruits | soda
| nearby[ExprD,ExprD]

ExprG : Id
| Id[ExprD(,ExprD)?]

Instruction : skip
| 'if' ExprD 'then' Instruction+ 'done'
| 'if' ExprD 'then' Instruction+ 'else' Instruction+ 'done'
| 'while' ExprD 'do' Instruction+ 'done'
| 'set' ExprG 'to' ExprD
| 'compute' ExprD
| 'next' Action

Action : 'move' ( north | south | east | west)
| 'shoot' ( north | south | east | west)
| 'use' ( map | radio | fruits | soda)
| 'do' nothing

FctDecl : Id 'as function' ((VarDecl (,VarDecl)*)?): (Scalar | void)
(declare local (VarDecl;)+) ?
'do' (Instruction)+ 'done'

ImpDecl : 'import' FileDecl

FileDecl : FileName.wld
FileName : Lettre (Chiffre | Lettre)*

root: ID;