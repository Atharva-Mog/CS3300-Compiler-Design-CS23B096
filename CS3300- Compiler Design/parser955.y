%{
#include <bits/stdc++.h>
using namespace std;
int yylex();
void yyerror(const char *s);
map<string,string> macros_body_exp;
map<string,string> macros_body_stmt;
map<string,vector <string>> macro_args_exp;
map<string,vector <string>> macro_args_stmt;
map<string,int> macro_type; //0 for expression, 1 for statement
set <string> iden;
%}

//%define parse.trace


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
// Goal:  Import MacroDefinitions MainClass TypeDeclarations YYEOF
// {
//    auto it=macro_type.begin();
//     while(it!=macro_type.end()){
//         cout<<"// Macro Name: "<<it->first;
//         if(it->second==0)
//             cout<<" (Expression Macro)\n";
//         else
//             cout<<" (Statement Macro)\n";
//         it++;
//     }
// }
//    ;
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
       $$=strdup("int ");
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
       //cout<<string(strdup($1))<<"\n";
       vector <string> args;
       string x="";
       for(int i=0;i<strlen($3);i++)
       {
           if($3[i]==',')
           {
               args.push_back(x);
               x="";
           }
           else if($3[i]!=' ')
           {
               x+=($3[i]);
           }
       }
       if(x.length()>0)
           args.push_back(x);
        
        if(macro_type[string(strdup($1))]==0)
        {
            yyerror("// Failed to parse macrojava code.");
            //cout<<"NOT A MACRO\n";
            //exit(0);
        }
        if(macro_args_stmt.find(string(strdup($1)))==macro_args_stmt.end())
        {
            yyerror("// Failed to parse macrojava code.");
            
        }
            vector<string> m_args=macro_args_stmt[string(strdup($1))];
             if(m_args.size()!=args.size())
            {
                yyerror("// Failed to parse macrojava code.");
                //cout<<"MISMATCH\n";
                //exit(0);
            }
                string m_body=macros_body_stmt[string(strdup($1))];
                 vector<string> placeholders;
for (int i = 0; i < m_args.size(); i++) {
    string placeholder = "__PLACEHOLDER" + to_string(i) + "__";
    placeholders.push_back(placeholder);

    regex arg_regex("\\b" + m_args[i] + "\\b"); // match whole identifier
    m_body = regex_replace(m_body, arg_regex, placeholder);
}

// Step 2: Replace placeholders with actual args
for (int i = 0; i < m_args.size(); i++) {
    string replace_with = "(" + args[i] + ")";
    m_body = regex_replace(m_body, regex(placeholders[i]), replace_with);
}
            //     for(int i=0;i<m_args.size();i++)
            //     {
            //         string to_replace=m_args[i];
            //         string replace_with=args[i];
            //         replace_with="("+replace_with+")";
            // //     regex id_regex(R"(^[A-Za-z_][A-Za-z0-9_]*$)");
            // // if (!regex_match(replace_with, id_regex)) {
            // //     // Not an identifier → wrap in parentheses
            // //     replace_with = "(" + replace_with + ")";
            // // }
            //         replace_with+=" ";  
            //         size_t pos = 0;
            //         while ((pos = m_body.find(to_replace, pos)) != string::npos) {
            //             m_body.replace(pos, to_replace.length(), replace_with);
            //             pos += replace_with.length();
            //         }
            //     }
                //cout<<m_body<<"\n";
                ss<<m_body;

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
// WhileStatement: WHILE LEFT_PARANTHESIS Expression RIGHT_PARANTHESIS Statement
//     ;
PrintStatement: PRINT LEFT_PARANTHESIS Expression RIGHT_PARANTHESIS SEMICOLON
{
   stringstream ss;
   ss << "System.out.println(" << $3 << ");\n";
   $$=strdup(ss.str().c_str());
}
   ;
// MacroStatement: Identifier LEFT_PARANTHESIS ExpressionsList RIGHT_PARANTHESIS SEMICOLON
//     ;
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
       //cout<<string(strdup($1))<<"\n";
       vector <string> args;
       string p=string(strdup($3));
       //cout<<p<<"\n";
       string x="";
       for(int i=0;i<p.length();i++)
       {
           if(p[i]==',')
           {
               args.push_back(x);
               x="";
           }
           else if(p[i]!=' ')
           {
               x+=(p[i]);
           }
       }
       if(x.length()>0)
           args.push_back(x);

        if(macro_type[string(strdup($1))]==1)
        {
            yyerror("// Failed to parse macrojava code.");
            //cout<<"NOT A MACRO\n";
            //exit(0);
        }
        
        if(macro_args_exp.find(string(strdup($1)))==macro_args_exp.end())
        {
            yyerror("// Failed to parse macrojava code.");
            
        }
            vector<string> m_args=macro_args_exp[string(strdup($1))];
            if(m_args.size()!=args.size())
            {
                yyerror("// Failed to parse macrojava code.");
                //cout<<"MISMATCH\n";
                //exit(0);
            }
                string m_body=macros_body_exp[string(strdup($1))];
                vector<string> placeholders;
for (int i = 0; i < m_args.size(); i++) {
    string placeholder = "__PLACEHOLDER" + to_string(i) + "__";
    placeholders.push_back(placeholder);

    regex arg_regex("\\b" + m_args[i] + "\\b"); // match whole identifier
    m_body = regex_replace(m_body, arg_regex, placeholder);
}

// Step 2: Replace placeholders with actual args
for (int i = 0; i < m_args.size(); i++) {
    string replace_with = "(" + args[i] + ")";
    m_body = regex_replace(m_body, regex(placeholders[i]), replace_with);
}
                //     size_t pos = 0;
                //     while ((pos = m_body.find(to_replace, pos)) != string::npos) {
                //         m_body.replace(pos, to_replace.length(), replace_with);
                //         pos += replace_with.length();
                //     }
                // }
                //cout<<m_body<<"\n";
                //ss<<"("+m_body+")";
                ss<<m_body;
                $$=strdup(ss.str().c_str());
           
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
// LambdaExpression: New_Expression RIGHT_ARROW Expression
//     ;
// LambdaExpression:LEFT_PARANTHESIS Identifier RIGHT_PARANTHESIS RIGHT_ARROW Expression
//     ;
// AndExpression:PrimaryExpression LOGICALAND PrimaryExpression
//     ;
// OrExpression:PrimaryExpression LOGICALOR PrimaryExpression
//     ;
// CompareExpression:PrimaryExpression LESSTHANEQUALTO PrimaryExpression
//     ;
// neqExpression:PrimaryExpression NOTEQUALTO PrimaryExpression
//     ;
// AddExpression:PrimaryExpression PLUS PrimaryExpression
//     ;
// MinusExpression:PrimaryExpression MINUS PrimaryExpression
//     ;
// TimesExpression:PrimaryExpression ASTERISK PrimaryExpression
//     ;
// DivExpression:PrimaryExpression DIVIDE PrimaryExpression
//     ;
// ArrayLookup:PrimaryExpression LEFT_SQUARE PrimaryExpression RIGHT_SQUARE
//     ;
// ArrayLength:PrimaryExpression DOT LENGTH
//     ;
// MessageSend:PrimaryExpression DOT Identifier LEFT_PARANTHESIS ExpressionsList RIGHT_PARANTHESIS
//     ;
// MacroExpression:Identifier LEFT_PARANTHESIS ExpressionsList RIGHT_PARANTHESIS
//     ;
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
// IntegerLiteral:INTEGER
//     ;
// TrueLiteral:TRUE
//     ;
// FalseLiteral:FALSE
//     ;
// Identifier:Identifier
//     ; 
// ThisExpression:THIS
//     ;
// ArrayAllocationExpression:NEW INT LEFT_SQUARE Expression RIGHT_SQUARE
//     ;
// AllocationExpression:NEW Identifier LEFT_PARANTHESIS RIGHT_PARANTHESIS
//     ;
// NotExpression:EXCLAMATION PrimaryExpression
//     ;
// New_Expression: RIGHT_ARROW Expression
//     | BracketExpression
//     ;
// BracketExpression:
//     ;
MacroDefinition: MacroDefExpression
       | MacroDefStatement
   ;
MacroDefStatement: HASHDEFINE Identifier LEFT_PARANTHESIS IdentifiersList RIGHT_PARANTHESIS Block
{
    

   macros_body_stmt[string(strdup($2))]=string($6);
    vector<string> args;
    string args_str=string($4);
    string f="";
    for(int i=0;i<args_str.length();i++)
    {
         if(args_str[i]==',')
            {
                args.push_back(f);
                f="";
            }
            else if(args_str[i]!=' ')
            {
                f+=args_str[i];
            }
    }
    if(f.length()>0)
        args.push_back(f);

    macro_args_stmt[string(strdup($2))]=args;
    macro_type[string(strdup($2))]=1; //statement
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
   macros_body_exp[(m_nm)]=m_body;
   vector<string> args;
    string args_str=string($4);
    string f="";
    for(int i=0;i<args_str.length();i++)
    {
            if(args_str[i]==',')
                {
                    args.push_back(f);
                    f="";
                }
                else if(args_str[i]!=' ')
                {
                    f+=args_str[i];
                }
    }
    if(f.length()>0)
        args.push_back(f);
    macro_args_exp[(m_nm)]=args;
    macro_type[m_nm]=0; //expression
  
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





