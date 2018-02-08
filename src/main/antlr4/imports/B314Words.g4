lexer grammar B314Words;

// keywords
AS          : 'as';
// Operators
PLUS        : '+';
IS          : 'is';
MINUS       : '-';
DIVISION    : '/';
MULTI       : '*';
MODULO      : '%';
ASSIGN      : '=';
GREATERTHAN : '>';
LESSTHAN    : '<';
LPAREN      : '(';
RPAREN      : ')';
AND         : 'and';
OR          : 'or';
NOT         : 'not';
// Identifiers
ID: LETTER (LETTER | DIGIT)* ;

Entier : MINUS?(DIGIT)+;

fragment LETTER: 'A'..'Z' | 'a'..'z' ;
fragment DIGIT: '0'..'9' ;

// Comments -> ignored

COMMENT: '/*' .*? '*/' -> skip;

// Whitespaces -> ignored

NEWLINE: '\r'? '\n'  -> skip ;
WS: [ \t]+ -> skip ;