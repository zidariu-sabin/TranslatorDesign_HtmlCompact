grammar test_interpreter;

PLUS   :  '+';
MINUS  :  '-';
INT    :  '0'..'9'+;

expression: INT PLUS;
