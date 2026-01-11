all:
	flex lexer.l
	
	bison -t -d -v parser.y
	
	g++	 lex.yy.c  parser.tab.c -lfl
	
	