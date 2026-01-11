%{
#include <bits/stdc++.h>
using namespace std;
int yylex();
void yyerror(const char *s);
class Macro{
    public:
    bool exp;
    vector <string> args;
    string body;
};
map <string,Macro> macros;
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
// Goal: Import MacroDefinitions MainClass TypeDeclarations YYEOF 
// {
// auto it = macros.begin();
// while(it != macros.end()) {
//     cout << it->first << endl;                // key (macro name)
//     cout << it->second.exp << endl;           // Macro.exp
//     for (int i = 0; i < (int)it->second.args.size(); i++) {
//         cout << it->second.args[i] << ' ';    // Macro.args
//     }
//     cout << endl;
//     cout << it->second.body << endl;          // Macro.body
//     ++it;                                     // ❗ don't forget to increment iterator
// }
// };   
// Goal : Import MacroDefinitions MainClass TypeDeclarations YYEOF 
// {
//    auto it=iden.begin();
//    while(it!=iden.end())
//    {
//        cout<<*it<<"\n";
//        it++;
//    }
// }
//     ;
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
        string nm=string(strdup($1));
        string a=string(strdup($3));
        if(macros.find(nm)==macros.end())
        {
            yyerror("");
        }
        Macro m=macros[nm];
        vector<string> args;
        string f="";
        for(int i=0;i<a.length();i++)
        {
                if(a[i]==',')
                    {
                        args.push_back(f);
                        f="";
                    }
                    else if(a[i]!=' ')
                    {
                        f+=a[i];
                    }

        }
        if(f.length()>0)
            args.push_back(f);
    
    if(m.args.size()!=args.size())
    {
        yyerror("");
    }

     string m_body=m.body;
        vector<string> tokens;
regex re(R"([A-Za-z_][A-Za-z0-9_]*|\d+|==|!=|<=|>=|[+\-*/=;(){}.\[\],])");

auto begin = sregex_iterator(m.body.begin(), m.body.end(), re);
auto end = sregex_iterator();
for (auto it = begin; it != end; ++it) {
    tokens.push_back(it->str());
}
for(int i=0;i<tokens.size();i++)
{
    for(int j=0;j<m.args.size();j++)    
    {
        if(tokens[i]==m.args[j])
        {
            string replace_with=args[j];
             if(iden.find(tokens[i])==iden.end())
            {
                replace_with="("+replace_with+")";
            }
            tokens[i]=replace_with;
            break;
        }
    }      
}
stringstream ss;
//ss<<"(";
for(int i=0;i<tokens.size();i++)
{
    ss<<tokens[i];
    if(i!=tokens.size()-1)
        ss<<" ";
}
ss<<"\n";
// ss<<")";
$$=strdup(ss.str().c_str());

    //  cout<<m_body<<"\n";
    //cout<<m_body<<"\n";
    // for(int i=0;i<m.args.size();i++)
    // {
    //     string to_replace=m.args[i];
    //     string replace_with=args[i];
    //      if(iden.find(to_replace)==iden.end())
    //     {
    //         replace_with="("+replace_with+")";
    //     }
    //     replace_with+=" ";
    //     size_t pos = 0;
    //     while ((pos = m_body.find(to_replace, pos)) != string::npos) {
    //         m_body.replace(pos, to_replace.length(), replace_with);
    //         pos += replace_with.length();
    //     }
    // }
    // if(m.exp)
    // {
    //     yyerror("");
    // }
    // stringstream ss;
    // ss<<m_body;
    // $$=strdup(ss.str().c_str());
   }
   //{
    //   stringstream ss;
    //    //cout<<string(strdup($1))<<"\n";
    //    vector <string> args;
    //    string x="";
    //    for(int i=0;i<strlen($3);i++)
    //    {
    //        if($3[i]==',')
    //        {
    //            args.push_back(x);
    //            x="";
    //        }
    //        else if($3[i]!=' ')
    //        {
    //            x+=($3[i]);
    //        }
    //    }
    //    if(x.length()>0)
    //        args.push_back(x);
        
    //     if(macro_args_stmt.find(string(strdup($1)))==macro_args_stmt.end())
    //     {
    //         yyerror("// Failed to parse macrojava code.");
            
    //     }
    //         vector<string> m_args=macro_args_stmt[string(strdup($1))];
    //          if(m_args.size()!=args.size())
    //         {
    //             yyerror("// Failed to parse macrojava code.");
    //             //cout<<"MISMATCH\n";
    //             //exit(0);
    //         }
    //             string m_body=macros_body_stmt[string(strdup($1))];
    //             for(int i=0;i<m_args.size();i++)
    //             {
    //                 string to_replace=m_args[i];
    //                 string replace_with=args[i];
    //                  if(iden.find(to_replace)==iden.end())
    //                 {
    //                     replace_with="("+replace_with+")";
    //                 }
    //                 replace_with+=" ";
    //                 size_t pos = 0;
    //                 while ((pos = m_body.find(to_replace, pos)) != string::npos) {
    //                     m_body.replace(pos, to_replace.length(), replace_with);
    //                     pos += replace_with.length();
    //                 }
    //             }
    //             //cout<<m_body<<"\n";
    //             ss<<m_body;

    //         $$=strdup(ss.str().c_str());
    //     }
        
   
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
     string nm=string(strdup($1));
        string a=string(strdup($3));
        if(macros.find(nm)==macros.end())
        {
            yyerror("");
        }
        Macro m=macros[nm];
        vector<string> args;
        string f="";
        for(int i=0;i<a.length();i++)
        {
                if(a[i]==',')
                    {
                        args.push_back(f);
                        f="";
                    }
                    else if(a[i]!=' ')
                    {
                        f+=a[i];
                    }

        }
        if(f.length()>0)
            args.push_back(f);
    
    // for(int i=0;i<args.size();i++)
    // {
    //    cout<<args[i]<<"\n";
    // }
    if(m.args.size()!=args.size())
    {
        yyerror("");
    }
    string m_body=m.body;
     vector<string> tokens;
regex re(R"([A-Za-z_][A-Za-z0-9_]*|\d+|==|!=|<=|>=|[+\-*/=;(){}.\[\],])");

auto begin = sregex_iterator(m.body.begin(), m.body.end(), re);
auto end = sregex_iterator();
for (auto it = begin; it != end; ++it) {
    tokens.push_back(it->str());
}
for (int i = 0; i < tokens.size(); i++) {
    for (int j = 0; j < m.args.size(); j++) {
        if (tokens[i] == m.args[j]) {
            string replace_with = args[j];

            // Check if replacement is a valid identifier (C/Java style)
            // identifier = starts with letter/underscore, followed by letters/digits/underscores
            regex id_regex(R"(^[A-Za-z_][A-Za-z0-9_]*$)");

            if (!regex_match(replace_with, id_regex)) {
                // Not an identifier → wrap in parentheses
                replace_with = "(" + replace_with + ")";
            }

            tokens[i] = replace_with;
            break;
        }
    }
}

stringstream ss;
 ss<<"(";
for(int i=0;i<tokens.size();i++)
{
    ss<<tokens[i];
    if(i!=tokens.size()-1)
        ss<<" ";
}
 ss<<")";
 ss<<"\n";
$$=strdup(ss.str().c_str());
   }
//    {

//    }
//    {
//        stringstream ss;
//        //cout<<string(strdup($1))<<"\n";
//        vector <string> args;
//        string p=string(strdup($3));
//        //cout<<p<<"\n";
//        string x="";
//        for(int i=0;i<p.length();i++)
//        {
//            if(p[i]==',')
//            {
//                args.push_back(x);
//                x="";
//            }
//            else if(p[i]!=' ')
//            {
//                x+=(p[i]);
//            }
//        }
//        if(x.length()>0)
//            args.push_back(x);
        
//         if(macro_args_exp.find(string(strdup($1)))==macro_args_exp.end())
//         {
//             yyerror("// Failed to parse macrojava code.");
            
//         }
//             vector<string> m_args=macro_args_exp[string(strdup($1))];
//             if(m_args.size()!=args.size())
//             {
//                 yyerror("// Failed to parse macrojava code.");
//                 //cout<<"MISMATCH\n";
//                 //exit(0);
//             }
//                 string m_body=macros_body_exp[string(strdup($1))];
//                 for(int i=0;i<m_args.size();i++)
//                 {
//                     string to_replace=m_args[i];
//                     //string replace_with="("+args[i]+")";
//                     string replace_with=args[i];
//                      if(iden.find(to_replace)==iden.end())
//                     {
//                         replace_with="("+replace_with+")";
//                     }
//                     replace_with+=" ";
//                     size_t pos = 0;
//                     while ((pos = m_body.find(to_replace, pos)) != string::npos) {
//                         m_body.replace(pos, to_replace.length(), replace_with);
//                         pos += replace_with.length();
//                     }
//                 }
//                 //cout<<m_body<<"\n";
//                 ssaryExpression NOTEQUALTO PrimaryExpression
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
    string m_nm=string($2);
    //cout<<"Defined macro: "<<m_nm<<"\n";
    //cout<<m_nm<<"\n";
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
    Macro m;
    m.exp=false;
    m.args=args;
    m.body=m_body;
    macros[m_nm]=m;
    //cout<<"Hello"<<endl;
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
   //macros_body_exp[(m_nm)]="("+m_body+")";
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
    
    Macro m;
    m.exp=true;
    m.args=args;
    m.body=m_body;
    macros[m_nm]=m;
  //cout<<"hello"<<endl;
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
//    #ifdef YYDEBUG
//    yydebug=1;
//    #endif
   yyparse();
   return 0;
}


void yyerror(const char *s)
{
   printf("// Failed to parse macrojava code.");
}





