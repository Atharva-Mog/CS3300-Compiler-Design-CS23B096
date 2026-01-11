/* A Bison parser, made by GNU Bison 3.8.2.  */

/* Bison interface for Yacc-like parsers in C

   Copyright (C) 1984, 1989-1990, 2000-2015, 2018-2021 Free Software Foundation,
   Inc.

   This program is free software: you can redistribute it and/or modify
   it under the terms of the GNU General Public License as published by
   the Free Software Foundation, either version 3 of the License, or
   (at your option) any later version.

   This program is distributed in the hope that it will be useful,
   but WITHOUT ANY WARRANTY; without even the implied warranty of
   MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
   GNU General Public License for more details.

   You should have received a copy of the GNU General Public License
   along with this program.  If not, see <https://www.gnu.org/licenses/>.  */

/* As a special exception, you may create a larger work that contains
   part or all of the Bison parser skeleton and distribute that work
   under terms of your choice, so long as that work isn't itself a
   parser generator using the skeleton or a modified version thereof
   as a parser skeleton.  Alternatively, if you modify or redistribute
   the parser skeleton itself, you may (at your option) remove this
   special exception, which will cause the skeleton and the resulting
   Bison output files to be licensed under the GNU General Public
   License without this special exception.

   This special exception was added by the Free Software Foundation in
   version 2.2 of Bison.  */

/* DO NOT RELY ON FEATURES THAT ARE NOT DOCUMENTED in the manual,
   especially those whose name start with YY_ or yy_.  They are
   private implementation details that can be changed or removed.  */

#ifndef YY_YY_PARSER_TAB_H_INCLUDED
# define YY_YY_PARSER_TAB_H_INCLUDED
/* Debug traces.  */
#ifndef YYDEBUG
# define YYDEBUG 1
#endif
#if YYDEBUG
extern int yydebug;
#endif

/* Token kinds.  */
#ifndef YYTOKENTYPE
# define YYTOKENTYPE
  enum yytokentype
  {
    YYEMPTY = -2,
    YYEOF = 0,                     /* "end of file"  */
    YYerror = 256,                 /* error  */
    YYUNDEF = 257,                 /* "invalid token"  */
    INT = 258,                     /* INT  */
    CLASS = 259,                   /* CLASS  */
    PUBLIC = 260,                  /* PUBLIC  */
    STATIC = 261,                  /* STATIC  */
    VOID = 262,                    /* VOID  */
    MAIN = 263,                    /* MAIN  */
    STRING = 264,                  /* STRING  */
    PRINT = 265,                   /* PRINT  */
    ASTERISK = 266,                /* ASTERISK  */
    EXTENDS = 267,                 /* EXTENDS  */
    RETURN = 268,                  /* RETURN  */
    QUESTIONMARK = 269,            /* QUESTIONMARK  */
    BOOLEAN = 270,                 /* BOOLEAN  */
    IF = 271,                      /* IF  */
    EQUALTO = 272,                 /* EQUALTO  */
    ELSE = 273,                    /* ELSE  */
    DO = 274,                      /* DO  */
    WHILE = 275,                   /* WHILE  */
    LOGICALAND = 276,              /* LOGICALAND  */
    LOGICALOR = 277,               /* LOGICALOR  */
    NOTEQUALTO = 278,              /* NOTEQUALTO  */
    LESSTHANEQUALTO = 279,         /* LESSTHANEQUALTO  */
    PLUS = 280,                    /* PLUS  */
    MINUS = 281,                   /* MINUS  */
    DIVIDE = 282,                  /* DIVIDE  */
    DOT = 283,                     /* DOT  */
    LENGTH = 284,                  /* LENGTH  */
    COMMA = 285,                   /* COMMA  */
    TRUE = 286,                    /* TRUE  */
    FALSE = 287,                   /* FALSE  */
    THIS = 288,                    /* THIS  */
    NEW = 289,                     /* NEW  */
    EXCLAMATION = 290,             /* EXCLAMATION  */
    HASHDEFINE = 291,              /* HASHDEFINE  */
    LEFT_BRACE = 292,              /* LEFT_BRACE  */
    RIGHT_BRACE = 293,             /* RIGHT_BRACE  */
    SEMICOLON = 294,               /* SEMICOLON  */
    RIGHT_PARANTHESIS = 295,       /* RIGHT_PARANTHESIS  */
    LEFT_PARANTHESIS = 296,        /* LEFT_PARANTHESIS  */
    INTEGER = 297,                 /* INTEGER  */
    IDENTIFIER = 298,              /* IDENTIFIER  */
    LEFT_SQUARE = 299,             /* LEFT_SQUARE  */
    RIGHT_SQUARE = 300,            /* RIGHT_SQUARE  */
    RIGHT_ARROW = 301,             /* RIGHT_ARROW  */
    IMPORT = 302,                  /* IMPORT  */
    FUNCTION = 303,                /* FUNCTION  */
    LESSTHAN = 304,                /* LESSTHAN  */
    GREATERTHAN = 305              /* GREATERTHAN  */
  };
  typedef enum yytokentype yytoken_kind_t;
#endif

/* Value type.  */
#if ! defined YYSTYPE && ! defined YYSTYPE_IS_DECLARED
union YYSTYPE
{
#line 18 "parser.y"

   char * val;

#line 118 "parser.tab.h"

};
typedef union YYSTYPE YYSTYPE;
# define YYSTYPE_IS_TRIVIAL 1
# define YYSTYPE_IS_DECLARED 1
#endif


extern YYSTYPE yylval;


int yyparse (void);


#endif /* !YY_YY_PARSER_TAB_H_INCLUDED  */
