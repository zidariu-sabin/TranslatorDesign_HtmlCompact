parser grammar syntactic_rules;

options {
    tokenVocab = lexical_analyzer;
}

htmlDocument
    : (htmlElement | htmlComment | htmlChardata)* EOF
    ;

htmlElement
    : TAG_OPEN TAG_NAME htmlAttribute* (
        TAG_CLOSE (htmlContent TAG_OPEN TAG_SLASH TAG_NAME TAG_CLOSE)?
        | TAG_SLASH_CLOSE
    )
    | TAG_OPEN TAG_NAME htmlAttribute* (
              TAG_CLOSE (htmlContent TAG_OPEN TAG_SLASH TAG_NAME TAG_CLOSE)?
          ) htmlChardata* (TAG_END_OPEN TAG_NAME TAG_CLOSE)
//    | script
//    | style
    ;


htmlContent
    : htmlChardata? ((htmlElement | htmlComment) htmlChardata?)*
    ;

htmlChardata
    : HTML_TEXT
    | WS
    ;

htmlAttribute
    : TAG_NAME (TAG_EQUALS ATTVALUE_VALUE)?
    ;

htmlComment
    : HTML_COMMENT
//    | HTML_CONDITIONAL_COMMENT
    ;