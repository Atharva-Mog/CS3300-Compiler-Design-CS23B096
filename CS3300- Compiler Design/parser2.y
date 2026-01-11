%{
#include <bits/stdc++.h>
using namespace std;
int yylex();
void yyerror(const char *s);
map <string,Macro> macros;
set <string> iden;
%}

//%define parse.trace

class Macro
{
    public:
    bool exp;
    vector <string> macros_args;
    string body;
}

%union
{
   char * val;
}


%token INT
%token CLASS
%token PUBLIC
%token STATIC
%token VOID
%token MAIN
%token STRING
%token PRINT
%token ASTERISK
%token EXTENDS
%token RETURN
%token QUESTIONMARK
%token BOOLEAN
%token IF
%token EQUALTO
%token ELSE
%token DO
%token WHILE
%token LOGICALAND
%token LOGICALOR
%token NOTEQUALTO
%token LESSTHANEQUALTO
%token PLUS
%token MINUS
%token DIVIDE
%token DOT
%token LENGTH
%token COMMA
%token TRUE
%token FALSE
%token THIS
%token NEW
%token EXCLAMATION
%token HASHDEFINE
%token LEFT_BRACE
%token RIGHT_BRACE
%token SEMICOLON
%token RIGHT_PARANTHESIS
%token LEFT_PARANTHESIS
%token <val>INTEGER
%token <val> IDENTIFIER
%token LEFT_SQUARE
%token RIGHT_SQUARE
%token RIGHT_ARROW
%token YYEOF
%token IMPORT
%token FUNCTION
%token LESSTHAN
%token GREATERTHAN


%type <val> TypeDeclarations TypeDeclaration MainClass ClassDeclaration ClassExtendsDeclaration
           VarDeclarations VarDeclaration MethodDeclarations MethodDeclaration Statements
           FormalParametersList FormalParameterList FormalParametersRest FormalParameter
           FormalParameterRest Type Statement Block IfStatement IfthenStatement IfthenElseStatement
           PrintStatement ExpressionsList ExpressionList ExpressionsRest ExpressionRest
           Expression PrimaryExpression IdentifierList IdentifierRest IdentifiersList Import
              MacroDefinition MacroDefExpression MacroDefStatement Identifier


%start Goal


%%
//Goal: Identifier {printf("Identified this");}


Goal: Import MacroDefinitions MainClass TypeDeclarations YYEOF {cout<<$1<<$3<<$4;} //auto it=macros_body.begin(); while(it!=macros.end()){cout<<it->first<<' '<<it->second<<endl; it++;}}
   ;
Import:IMPORT
{
   stringstream ss;
   ss <<"import java.util.function.Function;"<< "\n";
   $$=strdup(ss.str().c_str());
}
   | /* empty */
   {
       $$=strdup("");
   }
   ;
MacroDefinitions:MacroDefinition MacroDefinitions
   | /* empty */
   ;
TypeDeclarations: TypeDeclaration TypeDeclarations
{
   stringstream ss;
   ss << $1 << $2;
   $$=strdup(ss.str().c_str());
}
   | /* empty */
   {
       $$=strdup("");
   }
   ;
MainClass:CLASS Identifier LEFT_BRACE PUBLIC STATIC VOID MAIN LEFT_PARANTHESIS STRING LEFT_SQUARE RIGHT_SQUARE Identifier RIGHT_PARANTHESIS LEFT_BRACE PrintStatement RIGHT_BRACE RIGHT_BRACE
   {
       stringstream ss;
       ss << "class "<<$2<<" {\npublic static void main (String [] "<<$12<<") {\n" <<$15 << "}\n}\n";
       $$=strdup(ss.str().c_str());
   }
   ;
//MainClass:CLASS Identifier
TypeDeclaration:ClassDeclaration
{
   $$=$1;
}
   | ClassExtendsDeclaration
   {
    $$=$1;
   }
   ;
ClassDeclaration:CLASS Identifier LEFT_BRACE VarDeclarations MethodDeclarations RIGHT_BRACE
{
   stringstream ss;
   ss << "class "<<$2<<" {\n" <<$4 <<" "<<$5 << "}\n";
   $$=strdup(ss.str().c_str());
}
   ;
   ClassExtendsDeclaration:CLASS Identifier EXTENDS Identifier LEFT_BRACE VarDeclarations MethodDeclarations RIGHT_BRACE
{
   stringstream ss;
   ss << "class "<<$2<<" extends "<<$4<<" {\n" <<$6 <<" "<<$7 << "}\n";
   $$=strdup(ss.str().c_str());
}
   ;
VarDeclarations: VarDeclarations VarDeclaration
{
   stringstream ss;
   ss << $1<<" "<<$2;
   $$=strdup(ss.str().c_str());
}
   | /* empty */
   {
       $$=strdup("");
   }
   ;
VarDeclaration: Type Identifier SEMICOLON
{
   stringstream ss;
   ss << $1 << " " << $2 << ";\n";
   $$=strdup(ss.str().c_str());
}
   ;
MethodDeclarations: MethodDeclarations MethodDeclaration
{
   stringstream ss;
   ss << $1 << $2;
   $$=strdup(ss.str().c_str());
}
   | /* empty */
   {
       $$=strdup("");
   }
   ;
MethodDeclaration: PUBLIC Type Identifier LEFT_PARANTHESIS FormalParametersList RIGHT_PARANTHESIS LEFT_BRACE VarDeclarations Statements RETURN Expression SEMICOLON RIGHT_BRACE
{
   stringstream ss;
   ss << "public " << $2 << " " << $3 << "(" << $5 << ") {\n" << $8 << $9 << "return " << $11 << ";\n}\n";
   $$=strdup(ss.str().c_str());
}
   ;
Statements: Statement Statements
{
   stringstream ss;
   ss << $1 << $2;
   $$=strdup(ss.str().c_str());
}
   | /* empty */
   {
       $$=strdup("");
   }
   ;
FormalParametersList:FormalParameterList{
   stringstream ss;
   ss << $1;
   $$=strdup(ss.str().c_str());
}
   | /* empty */
   {
       $$=strdup("");
   }
   ;
FormalParameterList:FormalParameter FormalParametersRest
{
   stringstream ss;
   ss << $1 << $2;
   $$=strdup(ss.str().c_str());
}
;
FormalParametersRest: FormalParametersRest FormalParameterRest
{
   stringstream ss;
   ss << $1 << $2;
   $$=strdup(ss.str().c_str());
}
   | /* empty */
   {
       $$=strdup("");
   }
   ;
FormalParameter: Type Identifier
{
   stringstream ss;
   ss << $1 << " " << $2;
   $$=strdup(ss.str().c_str());
}
   ;
FormalParameterRest: COMMA FormalParameter
{
   stringstream ss;
   ss << ", " << $2;
   $$=strdup(ss.str().c_str());
}
   ;
Type: INT LEFT_SQUARE RIGHT_SQUARE
{
   $$=strdup("int[] ");
}
   | BOOLEAN
   {
       $$=strdup("boolean ");
   }
   | INT
   {
       $$=strdup("int");
   }
   | Identifier
   {
       stringstream ss;
       ss << $1<<" ";
       $$=strdup(ss.str().c_str());
   }
   | FUNCTION LESSTHAN Identifier COMMA Identifier GREATERTHAN
   {
       stringstream ss;
       ss << "Function<" << $3 << ", " << $5 << "> ";
       $$=strdup(ss.str().c_str());
   }
   ;

Statement: LEFT_BRACE Statements RIGHT_BRACE
{
   stringstream ss;
   ss << "{\n" << $2 << "}\n";
   $$=strdup(ss.str().c_str());
}
   | Identifier EQUALTO Expression SEMICOLON
   {
       stringstream ss;
       ss << $1 << " = " << $3 << ";\n";
       $$=strdup(ss.str().c_str());
   }
   |Identifier LEFT_SQUARE Expression RIGHT_SQUARE EQUALTO Expression SEMICOLON
   {
       stringstream ss;
       ss << $1 << "[" << $3 << "] = " << $6 << ";\n";
       $$=strdup(ss.str().c_str());
   }
   | IfStatement
   {
       $$=$1;
   }
   | WHILE LEFT_PARANTHESIS Expression RIGHT_PARANTHESIS Statement
   {
       stringstream ss;
       ss << "while(" << $3 << ") " << $5 << "\n";
       $$=strdup(ss.str().c_str());
   }
   | PRINT LEFT_PARANTHESIS Expression RIGHT_PARANTHESIS SEMICOLON {
       stringstream ss;
       ss << "System.out.println(" << $3 << ");\n";
       $$=strdup(ss.str().c_str());
   }
   |  Identifier LEFT_PARANTHESIS ExpressionsList RIGHT_PARANTHESIS SEMICOLON
   {
      stringstream ss;

      // Parse arguments from $3 while respecting nesting of (), [], {}
      vector<string> args;
      {
          string s = string($3 ? $3 : strdup(""));
          string cur; int p=0,b=0,c=0;
          for(char ch : s){
              if(ch==',' && p==0 && b==0 && c==0){
                  if(!cur.empty()){
                      // trim trailing spaces
                      while(!cur.empty() && isspace((unsigned char)cur.back())) cur.pop_back();
                      args.push_back(cur);
                      cur.clear();
                  }
              }else{
                  if(ch=='(') p++; else if(ch==')') p = max(0,p-1);
                  else if(ch=='[') b++; else if(ch==']') b = max(0,b-1);
                  else if(ch=='{') c++; else if(ch=='}') c = max(0,c-1);
                  cur.push_back(ch);
              }
          }
          // last arg
          if(!cur.empty()){
              while(!cur.empty() && isspace((unsigned char)cur.back())) cur.pop_back();
              args.push_back(cur);
          }
          // trim leading spaces of each
          for(string &t : args){
              size_t i=0; while(i<t.size() && isspace((unsigned char)t[i])) i++;
              t = t.substr(i);
          }
      }

      string name = string($1);
      auto it = macros.find(name);
      if(it == macros.end() || it->second.exp){ // not found or not a statement macro
          yyerror("// Failed to parse macrojava code.");
      }else{
          vector<string> m_args = it->second.macros_args;
          if(m_args.size()!=args.size()){
              yyerror("// Failed to parse macrojava code.");
          }else{
              string m_body = it->second.body;

              // Replace each formal with actual (token-boundary safe)
              for(size_t i=0;i<m_args.size();++i){
                  string to_replace = m_args[i];

                  string repl = args[i];
                  if(iden.find(to_replace)==iden.end()){
                      repl = "("+repl+")";
                  }
                  repl += " ";

                  // token-boundary replacement using regex
                  std::regex rgx("\\b"+to_replace+"\\b");
                  m_body = std::regex_replace(m_body, rgx, repl);
              }

              ss << m_body;
          }
      }

      $$=strdup(ss.str().c_str());
   }
        
   
   ;
Block: LEFT_BRACE Statements RIGHT_BRACE
   {
       stringstream ss;
       ss << "{\n" << $2 << "}\n";
       $$=strdup(ss.str().c_str());
   }
   ;
// AssignmentStatement:
//     ;
// ArrayAssignmentStatement:
//     ;
IfStatement: IfthenElseStatement
{
   $$=$1;
}
   | IfthenStatement
   {
   $$=$1;
   }
   ;
IfthenStatement: IF LEFT_PARANTHESIS Expression RIGHT_PARANTHESIS Statement
{
   stringstream ss;
   ss << "if(" << $3 << ") " << $5 << "\n";
   $$=strdup(ss.str().c_str());
}    
   ;
IfthenElseStatement: IF LEFT_PARANTHESIS Expression RIGHT_PARANTHESIS Statement ELSE Statement
{
   stringstream ss;
   ss << "if(" << $3 << ") " << $5 << " else " << $7 << "\n";
   $$=strdup(ss.str().c_str());
}
   ;
PrintStatement: PRINT LEFT_PARANTHESIS Expression RIGHT_PARANTHESIS SEMICOLON
{
   stringstream ss;
   ss << "System.out.println(" << $3 << ");\n";
   $$=strdup(ss.str().c_str());
}
   ;
ExpressionsList: ExpressionList
{
   stringstream ss;
   ss << $1;
   $$=strdup(ss.str().c_str());
}
   | /* empty */
   {
       $$=strdup("");
   }
   ;
Expression: PrimaryExpression LOGICALOR PrimaryExpression{
   stringstream ss;
   ss << $1 << " || " << $3;
   $$=strdup(ss.str().c_str());
}
   | PrimaryExpression LOGICALAND PrimaryExpression
   {
   stringstream ss;
   ss << $1 << " && " << $3;
   $$=strdup(ss.str().c_str());
   }
   |PrimaryExpression LESSTHANEQUALTO PrimaryExpression
   {
       stringstream ss;
       ss << $1 << " <= " << $3;
       $$=strdup(ss.str().c_str());
   }
   |PrimaryExpression NOTEQUALTO PrimaryExpression
   {
       stringstream ss;
       ss << $1 << " != " << $3;
       $$=strdup(ss.str().c_str());
   }
   | PrimaryExpression PLUS PrimaryExpression
   {
       stringstream ss;
       ss << $1 << " + " << $3;
       $$=strdup(ss.str().c_str());
   }
   |PrimaryExpression MINUS PrimaryExpression
   {
       stringstream ss;
       ss << $1 << " - " << $3;
       $$=strdup(ss.str().c_str());
   }
   |PrimaryExpression ASTERISK PrimaryExpression
   {
       stringstream ss;
       ss << $1 << " * " << $3;
       $$=strdup(ss.str().c_str());
   }
   |PrimaryExpression DIVIDE PrimaryExpression
   {
       stringstream ss;
       ss << $1 << " / " << $3;
       $$=strdup(ss.str().c_str());
   }
   |PrimaryExpression LEFT_SQUARE PrimaryExpression RIGHT_SQUARE
   {
       stringstream ss;
       ss << $1 << "[" << $3 << "]";
       $$=strdup(ss.str().c_str());
   }
   |PrimaryExpression DOT LENGTH
   {
       stringstream ss;
       ss << $1 << ".length";
       $$=strdup(ss.str().c_str());
   }
   |PrimaryExpression DOT Identifier LEFT_PARANTHESIS ExpressionsList RIGHT_PARANTHESIS
   {
       stringstream ss;
       ss << $1 << "." << $3 << "(" << $5 << ")";
       $$=strdup(ss.str().c_str());
   }
   |Identifier LEFT_PARANTHESIS ExpressionsList RIGHT_PARANTHESIS
   {
       stringstream ss;

       // Parse arguments from $3 with nesting awareness
       vector<string> args;
       {
           string s = string($3 ? $3 : strdup(""));
           string cur; int p=0,b=0,c=0;
           for(char ch : s){
               if(ch==',' && p==0 && b==0 && c==0){
                   if(!cur.empty()){
                       while(!cur.empty() && isspace((unsigned char)cur.back())) cur.pop_back();
                       args.push_back(cur);
                       cur.clear();
                   }
               }else{
                   if(ch=='(') p++; else if(ch==')') p = max(0,p-1);
                   else if(ch=='[') b++; else if(ch==']') b = max(0,b-1);
                   else if(ch=='{') c++; else if(ch=='}') c = max(0,c-1);
                   cur.push_back(ch);
               }
           }
           if(!cur.empty()){
               while(!cur.empty() && isspace((unsigned char)cur.back())) cur.pop_back();
               args.push_back(cur);
           }
           for(string &t : args){
               size_t i=0; while(i<t.size() && isspace((unsigned char)t[i])) i++;
               t = t.substr(i);
           }
       }

       string name = string($1);
       auto it = macros.find(name);
       if(it == macros.end() || !(it->second.exp)){ // not found or not an expression macro
           yyerror("// Failed to parse macrojava code.");
       }else{
           vector<string> m_args = it->second.macros_args;
           if(m_args.size()!=args.size()){
               yyerror("// Failed to parse macrojava code.");
           }else{
               string m_body = it->second.body;

               for(size_t i=0;i<m_args.size();++i){
                   string to_replace = m_args[i];

                   string repl = args[i];
                   if(iden.find(to_replace)==iden.end()){
                       repl = "("+repl+")";
                   }
                   repl += " ";

                   std::regex rgx("\\b"+to_replace+"\\b");
                   m_body = std::regex_replace(m_body, rgx, repl);
               }

               ss << "(" << m_body << ")";
               $$=strdup(ss.str().c_str());
           }
       }
   }
   |LEFT_PARANTHESIS Identifier RIGHT_ARROW Expression   /*lambda*/
   {
       stringstream ss;
       ss << "(" << $2 << ") -> " << $4;
       $$=strdup(ss.str().c_str());
   }
   |PrimaryExpression
   {
       stringstream ss;
       ss << $1;
       $$=strdup(ss.str().c_str());
   }
   ;
ExpressionList:Expression ExpressionsRest
{
   stringstream ss;
   ss << $1 << $2;
   $$=strdup(ss.str().c_str());
}
   ;
ExpressionsRest: ExpressionsRest ExpressionRest
{
   stringstream ss;
   ss << $1 << $2;
   $$=strdup(ss.str().c_str());
}
   | /* empty */
   {
       $$=strdup("");
   }
   ;
ExpressionRest: COMMA Expression
{
   stringstream ss;
   ss << ", " << $2;
   $$=strdup(ss.str().c_str());
}
   ;
PrimaryExpression: INTEGER
{
   stringstream ss;
   ss << $1<<" ";
   $$=strdup(ss.str().c_str());
}
   | TRUE
   {
   stringstream ss;
   ss << "true ";
   $$=strdup(ss.str().c_str());
   }
   | FALSE
   {
   stringstream ss;
   ss << "false ";
   $$=strdup(ss.str().c_str());
   }
   | Identifier
   {
   stringstream ss;
   ss << $1<<" ";
   $$=strdup(ss.str().c_str());
   }
   | THIS
   {
   stringstream ss;
   ss << "this ";
   $$=strdup(ss.str().c_str());
   }
   | NEW INT LEFT_SQUARE Expression RIGHT_SQUARE
   {
       stringstream ss;
       ss << "new int[" << $4 << "]";
       $$=strdup(ss.str().c_str());
   }
   | NEW Identifier LEFT_PARANTHESIS RIGHT_PARANTHESIS
   {
       stringstream ss;
       ss << "new " << $2 << "()";
       $$=strdup(ss.str().c_str());
   }
   | EXCLAMATION Expression
   {
       stringstream ss;
       ss << "!" << $2;
       $$=strdup(ss.str().c_str());
   }
   | LEFT_PARANTHESIS Expression RIGHT_PARANTHESIS
   {
       stringstream ss;
       ss << "(" << $2 << ")";
       $$=strdup(ss.str().c_str());
   }
   ;
MacroDefinition: MacroDefExpression
       | MacroDefStatement
   ;
MacroDefStatement: HASHDEFINE Identifier LEFT_PARANTHESIS IdentifiersList RIGHT_PARANTHESIS Block
{
   string m_nm=string($2);
    string m_args=string($4);
    string m_body=string($6);
    vector <string> args;
    string f="";
    for(int i=0;i<m_args.length();i++)
    {
            if(m_args[i]==',')
            {
                args.push_back(f);
                f="";
            }
            else if(m_args[i]!=' ')
            {
                f+=m_args[i];
            }
    }
    if(f.length()>0)
        args.push_back(f);
    Macro m(false,args,m_body);
    macros[m_nm]=m;
}
   ;
IdentifiersList: IdentifierList
{
   stringstream ss;
   ss << $1;
   $$=strdup(ss.str().c_str());
}
   | /* empty */
   {
       $$=strdup("");
   }
   ;
MacroDefExpression: HASHDEFINE Identifier LEFT_PARANTHESIS IdentifiersList RIGHT_PARANTHESIS LEFT_PARANTHESIS Expression RIGHT_PARANTHESIS
{
   string m_nm=string($2);
   string m_args=string($4);
   string m_body=string($7);
   vector <string> args;
   string f="";
    for(int i=0;i<m_args.length();i++)
    {
         if(m_args[i]==',')
            {
                args.push_back(f);
                f="";
            }
            else if(m_args[i]!=' ')
            {
                f+=m_args[i];
            }
    }
    if(f.length()>0)
        args.push_back(f);
    
    Macro m(true,args,m_body);
    macros[m_nm]=m;
  
}
   ;
Identifier :IDENTIFIER
{
    $$=$1;
    string x=string(strdup($1));
    iden.insert(x);

}
IdentifierList:Identifier IdentifierRest
{
   stringstream ss;
   ss << $1 << $2;
   $$=strdup(ss.str().c_str());
}
   ;
IdentifierRest: COMMA Identifier IdentifierRest
{
   stringstream ss;
   ss << ", " << $2 << $3;
   $$=strdup(ss.str().c_str());
}
   | /* empty */
   {
       $$=strdup("");
   }
   ;
%%


int main(void)
{
   // #ifdef YYDEBUG
   // yydebug=1;
   // #endif
   yyparse();
   return 0;
}


void yyerror(const char *s)
{
   printf("// Failed to parse macrojava code.");
}
