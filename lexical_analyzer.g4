lexer grammar lexical_analyzer;



TAG_OPEN: '<' -> pushMode(TAG);
TAG_END_OPEN: '</' -> pushMode(TAG);


NAME: [a-zA-Z! ]+;

//comments and whitespace
HTML_COMMENT: '<!--' .*? '-->';
WS: (' ' | '\t' | '\r'? '\n')+ ->skip;
HTML_TEXT: ~'<'+;


//start attribute mode
TAG_EQUALS: '=' -> pushMode(ATTVALUE);

//lexing mode for tags
mode TAG;
TAG_NAME: TAG_NameStartChar TAG_NameChar*;

TAG_CLOSE: '>' -> popMode;
TAG_SLASH_CLOSE: TAG_SLASH '>' -> popMode;
TAG_SLASH: '/';

//lexing mode for attribute values
mode ATTVALUE;

ATTVALUE_VALUE: ' '* ATTRIBUTE -> popMode;

ATTRIBUTE: DOUBLE_QUOTE_STRING | SINGLE_QUOTE_STRING | ATTCHARS | HEXCHARS | DECCHARS;


//common reusable regex
fragment HEXCHARS: '#' HEXDIGIT+;

fragment HEXDIGIT: [a-fA-F0-9];

fragment DIGIT: [0-9];

fragment TAG_NameChar:
    TAG_NameStartChar
    | '-'
    | '_'
    | '.'
    | DIGIT
;

fragment TAG_NameStartChar:
    [:a-zA-Z]
;

fragment ATTCHARS: ATTCHAR+ ' '?;

fragment ATTCHAR: '-' | '_' | '.' | '/' | '+' | ',' | '?' | '=' | ':' | ';' | '#' | [0-9a-zA-Z];


fragment DECCHARS: DIGIT+ '%'?;

fragment DOUBLE_QUOTE_STRING: '"' ~[<"]* '"';

fragment SINGLE_QUOTE_STRING: '\'' ~[<']* '\'';