%{
#include<bits/stdc++.h>
#include "parser.tab.h"
void yyerror(const char *s);
using namespace std;
%}
 

%% 

"//".*        {}   /*ignoring single line comments*/
"/*"([^*]|\*+[^*/])*"*"+"/"   {}  /*ignoring multi line comments*/  
[\t\n\r\f ]+ {}   /*ignoring spaces */
"int"  {return INT;} 
"class" {return CLASS;}
"public" {return PUBLIC;}
"static" {return STATIC;}
"void"   {return VOID;}
"main"   {return MAIN;}
"String" {return STRING;}
"System.out.println" {return PRINT;}
"*"        {return ASTERISK;}
"extends" {return EXTENDS;}
"return" {return RETURN ;}
"?"     {return QUESTIONMARK;}
"boolean" {return BOOLEAN;}
"if"  {return IF;}
"="   {return EQUALTO;}
"else" {return ELSE;}
"do"  {return DO;}
"while" {return WHILE;}
"&&"    {return LOGICALAND;}
"||"    {return LOGICALOR;}
"!="  {return NOTEQUALTO;} 
"<="   {return LESSTHANEQUALTO;}
"<"  {return LESSTHAN;}
">" {return GREATERTHAN;}
"+"     {return PLUS;}
"-"      {return MINUS;}
"/"       {return DIVIDE;}
"."     {return DOT;}
"length"  {return LENGTH;}
","     {return COMMA;}
"true"  {return TRUE;}
"false"  {return FALSE;}
"this"  {return THIS;}
"new"   {return NEW;}
"!"   {return EXCLAMATION;}
"#define"  {return HASHDEFINE;}
"import java.util.function.Function;" {return IMPORT;}
"(" { return LEFT_PARANTHESIS;}
";" {return SEMICOLON;}
")" {return RIGHT_PARANTHESIS;}
"{" {return LEFT_BRACE;}
"}" {return RIGHT_BRACE;}
"[" {return LEFT_SQUARE;}
"]" {return RIGHT_SQUARE;}
")"[ \t]*"->" {return RIGHT_ARROW;}
"Function" {return FUNCTION;}
[0]|[1-9][0-9]* {yylval.val=strdup(yytext);return INTEGER;}
[a-zA-Z_$][a-zA-Z0-9_$]*  {yylval.val=strdup(yytext);return IDENTIFIER;}


%%

int yywrap(void)
{
    return 1;
}

