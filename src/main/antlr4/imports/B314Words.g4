lexer grammar B314Words;

ARENA       : 'arena';
// keywords
AS          : 'as';
// Operators
PLUS        : '+';
IS          : 'is';
MINUS       : '-';
DIVISION    : '/';
MULTI       : '*';
MODULO      : '%';
EQUALS      : '=';
GREATERTHAN : '>';
LESSTHAN    : '<';
LPAREN      : '(';
RPAREN      : ')';
COMMA       : ',';
SEMICOLON   : ';';
COLON       : ':';
LBRACKET    : '[';
RBRACKET    : ']';
AND         : 'and';
OR          : 'or';
NOT         : 'not';
DECLARE     : 'declare';
RETURN      : 'return';
RETAIN      : 'retain';
LOCAL       : 'local';
WHEN        : 'when';
YOUR        : 'your';
TURN        : 'turn';
BY          : 'by';
DEFAULT     : 'default';
DO          : 'do';
DONE        : 'done';
IF          : 'if';
THEN        : 'then';
ELSE        : 'else';
FUNCTION    : 'function';
IMPORT      : 'import';
MOVE        : 'move';
SHOOT       : 'shoot';
USE         : 'use';
COMPUTE     : 'compute';
NEXT        : 'next';
WHILE       : 'while';
SET         : 'set';
NOTHING     : 'nothing';
TRUE        : 'true';
FALSE       : 'false';
NOINSTR     : 'skip';
COUNT       : 'count';
LATITUDE    : 'latitude';
LONGITUDE   : 'longitude';
GRID        : 'grid';
SIZE        : 'size';
LIFE        : 'life';
NEARBY      : 'nearby';
TO          : 'to';
//PRIMITIVES

INTEGER     : 'integer';
BOOLEAN     : 'boolean';
SQUARE      : 'square';
VOID        : 'void';

//ITEMS

//Usables
MAP         : 'map';
RADIO       : 'radio';
FRUITS      : 'fruits';
SODA        : 'soda';

//directions

NORTH       : 'north';
SOUTH       : 'south';
EAST        : 'east';
WEST        : 'west';

//INTERACT
ZOMBIE      : 'zombie';
PLAYER      : 'player';
ENNEMI      : 'ennemi';
AMMO        : 'ammo';
GRAAL       : 'graal';

//CASE
DIRT        : 'dirt';
ROCK        : 'rock';
VINES       : 'vines';

// Identifiers
ID: LETTER (LETTER | DIGIT)* ;
POSITIVE: (DIGIT)+;

fragment LETTER: 'A'..'Z' | 'a'..'z' ;
fragment DIGIT: '0'..'9' ;

// Comments -> ignored

COMMENT: '/*' .*? '*/' -> skip;

// Whitespaces -> ignored

NEWLINE: '\r'? '\n'  -> skip ;
WS: [ \t]+ -> skip ;

//EXTENSIONS
// Maybe removed later

EXTENSION   : '.wld';