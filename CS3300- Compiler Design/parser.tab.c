/* A Bison parser, made by GNU Bison 3.8.2.  */

/* Bison implementation for Yacc-like parsers in C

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

/* C LALR(1) parser skeleton written by Richard Stallman, by
   simplifying the original so-called "semantic" parser.  */

/* DO NOT RELY ON FEATURES THAT ARE NOT DOCUMENTED in the manual,
   especially those whose name start with YY_ or yy_.  They are
   private implementation details that can be changed or removed.  */

/* All symbols defined below should begin with yy or YY, to avoid
   infringing on user name space.  This should be done even for local
   variables, as they might otherwise be expanded by user macros.
   There are some unavoidable exceptions within include files to
   define necessary library symbols; they are noted "INFRINGES ON
   USER NAME SPACE" below.  */

/* Identify Bison output, and Bison version.  */
#define YYBISON 30802

/* Bison version string.  */
#define YYBISON_VERSION "3.8.2"

/* Skeleton name.  */
#define YYSKELETON_NAME "yacc.c"

/* Pure parsers.  */
#define YYPURE 0

/* Push parsers.  */
#define YYPUSH 0

/* Pull parsers.  */
#define YYPULL 1




/* First part of user prologue.  */
#line 1 "parser.y"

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

#line 84 "parser.tab.c"

# ifndef YY_CAST
#  ifdef __cplusplus
#   define YY_CAST(Type, Val) static_cast<Type> (Val)
#   define YY_REINTERPRET_CAST(Type, Val) reinterpret_cast<Type> (Val)
#  else
#   define YY_CAST(Type, Val) ((Type) (Val))
#   define YY_REINTERPRET_CAST(Type, Val) ((Type) (Val))
#  endif
# endif
# ifndef YY_NULLPTR
#  if defined __cplusplus
#   if 201103L <= __cplusplus
#    define YY_NULLPTR nullptr
#   else
#    define YY_NULLPTR 0
#   endif
#  else
#   define YY_NULLPTR ((void*)0)
#  endif
# endif

#include "parser.tab.h"
/* Symbol kind.  */
enum yysymbol_kind_t
{
  YYSYMBOL_YYEMPTY = -2,
  YYSYMBOL_YYEOF = 0,                      /* "end of file"  */
  YYSYMBOL_YYerror = 1,                    /* error  */
  YYSYMBOL_YYUNDEF = 2,                    /* "invalid token"  */
  YYSYMBOL_INT = 3,                        /* INT  */
  YYSYMBOL_CLASS = 4,                      /* CLASS  */
  YYSYMBOL_PUBLIC = 5,                     /* PUBLIC  */
  YYSYMBOL_STATIC = 6,                     /* STATIC  */
  YYSYMBOL_VOID = 7,                       /* VOID  */
  YYSYMBOL_MAIN = 8,                       /* MAIN  */
  YYSYMBOL_STRING = 9,                     /* STRING  */
  YYSYMBOL_PRINT = 10,                     /* PRINT  */
  YYSYMBOL_ASTERISK = 11,                  /* ASTERISK  */
  YYSYMBOL_EXTENDS = 12,                   /* EXTENDS  */
  YYSYMBOL_RETURN = 13,                    /* RETURN  */
  YYSYMBOL_QUESTIONMARK = 14,              /* QUESTIONMARK  */
  YYSYMBOL_BOOLEAN = 15,                   /* BOOLEAN  */
  YYSYMBOL_IF = 16,                        /* IF  */
  YYSYMBOL_EQUALTO = 17,                   /* EQUALTO  */
  YYSYMBOL_ELSE = 18,                      /* ELSE  */
  YYSYMBOL_DO = 19,                        /* DO  */
  YYSYMBOL_WHILE = 20,                     /* WHILE  */
  YYSYMBOL_LOGICALAND = 21,                /* LOGICALAND  */
  YYSYMBOL_LOGICALOR = 22,                 /* LOGICALOR  */
  YYSYMBOL_NOTEQUALTO = 23,                /* NOTEQUALTO  */
  YYSYMBOL_LESSTHANEQUALTO = 24,           /* LESSTHANEQUALTO  */
  YYSYMBOL_PLUS = 25,                      /* PLUS  */
  YYSYMBOL_MINUS = 26,                     /* MINUS  */
  YYSYMBOL_DIVIDE = 27,                    /* DIVIDE  */
  YYSYMBOL_DOT = 28,                       /* DOT  */
  YYSYMBOL_LENGTH = 29,                    /* LENGTH  */
  YYSYMBOL_COMMA = 30,                     /* COMMA  */
  YYSYMBOL_TRUE = 31,                      /* TRUE  */
  YYSYMBOL_FALSE = 32,                     /* FALSE  */
  YYSYMBOL_THIS = 33,                      /* THIS  */
  YYSYMBOL_NEW = 34,                       /* NEW  */
  YYSYMBOL_EXCLAMATION = 35,               /* EXCLAMATION  */
  YYSYMBOL_HASHDEFINE = 36,                /* HASHDEFINE  */
  YYSYMBOL_LEFT_BRACE = 37,                /* LEFT_BRACE  */
  YYSYMBOL_RIGHT_BRACE = 38,               /* RIGHT_BRACE  */
  YYSYMBOL_SEMICOLON = 39,                 /* SEMICOLON  */
  YYSYMBOL_RIGHT_PARANTHESIS = 40,         /* RIGHT_PARANTHESIS  */
  YYSYMBOL_LEFT_PARANTHESIS = 41,          /* LEFT_PARANTHESIS  */
  YYSYMBOL_INTEGER = 42,                   /* INTEGER  */
  YYSYMBOL_IDENTIFIER = 43,                /* IDENTIFIER  */
  YYSYMBOL_LEFT_SQUARE = 44,               /* LEFT_SQUARE  */
  YYSYMBOL_RIGHT_SQUARE = 45,              /* RIGHT_SQUARE  */
  YYSYMBOL_RIGHT_ARROW = 46,               /* RIGHT_ARROW  */
  YYSYMBOL_IMPORT = 47,                    /* IMPORT  */
  YYSYMBOL_FUNCTION = 48,                  /* FUNCTION  */
  YYSYMBOL_LESSTHAN = 49,                  /* LESSTHAN  */
  YYSYMBOL_GREATERTHAN = 50,               /* GREATERTHAN  */
  YYSYMBOL_YYACCEPT = 51,                  /* $accept  */
  YYSYMBOL_Goal = 52,                      /* Goal  */
  YYSYMBOL_Import = 53,                    /* Import  */
  YYSYMBOL_MacroDefinitions = 54,          /* MacroDefinitions  */
  YYSYMBOL_TypeDeclarations = 55,          /* TypeDeclarations  */
  YYSYMBOL_MainClass = 56,                 /* MainClass  */
  YYSYMBOL_TypeDeclaration = 57,           /* TypeDeclaration  */
  YYSYMBOL_ClassDeclaration = 58,          /* ClassDeclaration  */
  YYSYMBOL_ClassExtendsDeclaration = 59,   /* ClassExtendsDeclaration  */
  YYSYMBOL_VarDeclarations = 60,           /* VarDeclarations  */
  YYSYMBOL_VarDeclaration = 61,            /* VarDeclaration  */
  YYSYMBOL_MethodDeclarations = 62,        /* MethodDeclarations  */
  YYSYMBOL_MethodDeclaration = 63,         /* MethodDeclaration  */
  YYSYMBOL_Statements = 64,                /* Statements  */
  YYSYMBOL_FormalParametersList = 65,      /* FormalParametersList  */
  YYSYMBOL_FormalParameterList = 66,       /* FormalParameterList  */
  YYSYMBOL_FormalParametersRest = 67,      /* FormalParametersRest  */
  YYSYMBOL_FormalParameter = 68,           /* FormalParameter  */
  YYSYMBOL_FormalParameterRest = 69,       /* FormalParameterRest  */
  YYSYMBOL_Type = 70,                      /* Type  */
  YYSYMBOL_Statement = 71,                 /* Statement  */
  YYSYMBOL_Block = 72,                     /* Block  */
  YYSYMBOL_IfStatement = 73,               /* IfStatement  */
  YYSYMBOL_IfthenStatement = 74,           /* IfthenStatement  */
  YYSYMBOL_IfthenElseStatement = 75,       /* IfthenElseStatement  */
  YYSYMBOL_PrintStatement = 76,            /* PrintStatement  */
  YYSYMBOL_ExpressionsList = 77,           /* ExpressionsList  */
  YYSYMBOL_Expression = 78,                /* Expression  */
  YYSYMBOL_ExpressionList = 79,            /* ExpressionList  */
  YYSYMBOL_ExpressionsRest = 80,           /* ExpressionsRest  */
  YYSYMBOL_ExpressionRest = 81,            /* ExpressionRest  */
  YYSYMBOL_PrimaryExpression = 82,         /* PrimaryExpression  */
  YYSYMBOL_MacroDefinition = 83,           /* MacroDefinition  */
  YYSYMBOL_MacroDefStatement = 84,         /* MacroDefStatement  */
  YYSYMBOL_IdentifiersList = 85,           /* IdentifiersList  */
  YYSYMBOL_MacroDefExpression = 86,        /* MacroDefExpression  */
  YYSYMBOL_Identifier = 87,                /* Identifier  */
  YYSYMBOL_IdentifierList = 88,            /* IdentifierList  */
  YYSYMBOL_IdentifierRest = 89             /* IdentifierRest  */
};
typedef enum yysymbol_kind_t yysymbol_kind_t;




#ifdef short
# undef short
#endif

/* On compilers that do not define __PTRDIFF_MAX__ etc., make sure
   <limits.h> and (if available) <stdint.h> are included
   so that the code can choose integer types of a good width.  */

#ifndef __PTRDIFF_MAX__
# include <limits.h> /* INFRINGES ON USER NAME SPACE */
# if defined __STDC_VERSION__ && 199901 <= __STDC_VERSION__
#  include <stdint.h> /* INFRINGES ON USER NAME SPACE */
#  define YY_STDINT_H
# endif
#endif

/* Narrow types that promote to a signed type and that can represent a
   signed or unsigned integer of at least N bits.  In tables they can
   save space and decrease cache pressure.  Promoting to a signed type
   helps avoid bugs in integer arithmetic.  */

#ifdef __INT_LEAST8_MAX__
typedef __INT_LEAST8_TYPE__ yytype_int8;
#elif defined YY_STDINT_H
typedef int_least8_t yytype_int8;
#else
typedef signed char yytype_int8;
#endif

#ifdef __INT_LEAST16_MAX__
typedef __INT_LEAST16_TYPE__ yytype_int16;
#elif defined YY_STDINT_H
typedef int_least16_t yytype_int16;
#else
typedef short yytype_int16;
#endif

/* Work around bug in HP-UX 11.23, which defines these macros
   incorrectly for preprocessor constants.  This workaround can likely
   be removed in 2023, as HPE has promised support for HP-UX 11.23
   (aka HP-UX 11i v2) only through the end of 2022; see Table 2 of
   <https://h20195.www2.hpe.com/V2/getpdf.aspx/4AA4-7673ENW.pdf>.  */
#ifdef __hpux
# undef UINT_LEAST8_MAX
# undef UINT_LEAST16_MAX
# define UINT_LEAST8_MAX 255
# define UINT_LEAST16_MAX 65535
#endif

#if defined __UINT_LEAST8_MAX__ && __UINT_LEAST8_MAX__ <= __INT_MAX__
typedef __UINT_LEAST8_TYPE__ yytype_uint8;
#elif (!defined __UINT_LEAST8_MAX__ && defined YY_STDINT_H \
       && UINT_LEAST8_MAX <= INT_MAX)
typedef uint_least8_t yytype_uint8;
#elif !defined __UINT_LEAST8_MAX__ && UCHAR_MAX <= INT_MAX
typedef unsigned char yytype_uint8;
#else
typedef short yytype_uint8;
#endif

#if defined __UINT_LEAST16_MAX__ && __UINT_LEAST16_MAX__ <= __INT_MAX__
typedef __UINT_LEAST16_TYPE__ yytype_uint16;
#elif (!defined __UINT_LEAST16_MAX__ && defined YY_STDINT_H \
       && UINT_LEAST16_MAX <= INT_MAX)
typedef uint_least16_t yytype_uint16;
#elif !defined __UINT_LEAST16_MAX__ && USHRT_MAX <= INT_MAX
typedef unsigned short yytype_uint16;
#else
typedef int yytype_uint16;
#endif

#ifndef YYPTRDIFF_T
# if defined __PTRDIFF_TYPE__ && defined __PTRDIFF_MAX__
#  define YYPTRDIFF_T __PTRDIFF_TYPE__
#  define YYPTRDIFF_MAXIMUM __PTRDIFF_MAX__
# elif defined PTRDIFF_MAX
#  ifndef ptrdiff_t
#   include <stddef.h> /* INFRINGES ON USER NAME SPACE */
#  endif
#  define YYPTRDIFF_T ptrdiff_t
#  define YYPTRDIFF_MAXIMUM PTRDIFF_MAX
# else
#  define YYPTRDIFF_T long
#  define YYPTRDIFF_MAXIMUM LONG_MAX
# endif
#endif

#ifndef YYSIZE_T
# ifdef __SIZE_TYPE__
#  define YYSIZE_T __SIZE_TYPE__
# elif defined size_t
#  define YYSIZE_T size_t
# elif defined __STDC_VERSION__ && 199901 <= __STDC_VERSION__
#  include <stddef.h> /* INFRINGES ON USER NAME SPACE */
#  define YYSIZE_T size_t
# else
#  define YYSIZE_T unsigned
# endif
#endif

#define YYSIZE_MAXIMUM                                  \
  YY_CAST (YYPTRDIFF_T,                                 \
           (YYPTRDIFF_MAXIMUM < YY_CAST (YYSIZE_T, -1)  \
            ? YYPTRDIFF_MAXIMUM                         \
            : YY_CAST (YYSIZE_T, -1)))

#define YYSIZEOF(X) YY_CAST (YYPTRDIFF_T, sizeof (X))


/* Stored state numbers (used for stacks). */
typedef yytype_uint8 yy_state_t;

/* State numbers in computations.  */
typedef int yy_state_fast_t;

#ifndef YY_
# if defined YYENABLE_NLS && YYENABLE_NLS
#  if ENABLE_NLS
#   include <libintl.h> /* INFRINGES ON USER NAME SPACE */
#   define YY_(Msgid) dgettext ("bison-runtime", Msgid)
#  endif
# endif
# ifndef YY_
#  define YY_(Msgid) Msgid
# endif
#endif


#ifndef YY_ATTRIBUTE_PURE
# if defined __GNUC__ && 2 < __GNUC__ + (96 <= __GNUC_MINOR__)
#  define YY_ATTRIBUTE_PURE __attribute__ ((__pure__))
# else
#  define YY_ATTRIBUTE_PURE
# endif
#endif

#ifndef YY_ATTRIBUTE_UNUSED
# if defined __GNUC__ && 2 < __GNUC__ + (7 <= __GNUC_MINOR__)
#  define YY_ATTRIBUTE_UNUSED __attribute__ ((__unused__))
# else
#  define YY_ATTRIBUTE_UNUSED
# endif
#endif

/* Suppress unused-variable warnings by "using" E.  */
#if ! defined lint || defined __GNUC__
# define YY_USE(E) ((void) (E))
#else
# define YY_USE(E) /* empty */
#endif

/* Suppress an incorrect diagnostic about yylval being uninitialized.  */
#if defined __GNUC__ && ! defined __ICC && 406 <= __GNUC__ * 100 + __GNUC_MINOR__
# if __GNUC__ * 100 + __GNUC_MINOR__ < 407
#  define YY_IGNORE_MAYBE_UNINITIALIZED_BEGIN                           \
    _Pragma ("GCC diagnostic push")                                     \
    _Pragma ("GCC diagnostic ignored \"-Wuninitialized\"")
# else
#  define YY_IGNORE_MAYBE_UNINITIALIZED_BEGIN                           \
    _Pragma ("GCC diagnostic push")                                     \
    _Pragma ("GCC diagnostic ignored \"-Wuninitialized\"")              \
    _Pragma ("GCC diagnostic ignored \"-Wmaybe-uninitialized\"")
# endif
# define YY_IGNORE_MAYBE_UNINITIALIZED_END      \
    _Pragma ("GCC diagnostic pop")
#else
# define YY_INITIAL_VALUE(Value) Value
#endif
#ifndef YY_IGNORE_MAYBE_UNINITIALIZED_BEGIN
# define YY_IGNORE_MAYBE_UNINITIALIZED_BEGIN
# define YY_IGNORE_MAYBE_UNINITIALIZED_END
#endif
#ifndef YY_INITIAL_VALUE
# define YY_INITIAL_VALUE(Value) /* Nothing. */
#endif

#if defined __cplusplus && defined __GNUC__ && ! defined __ICC && 6 <= __GNUC__
# define YY_IGNORE_USELESS_CAST_BEGIN                          \
    _Pragma ("GCC diagnostic push")                            \
    _Pragma ("GCC diagnostic ignored \"-Wuseless-cast\"")
# define YY_IGNORE_USELESS_CAST_END            \
    _Pragma ("GCC diagnostic pop")
#endif
#ifndef YY_IGNORE_USELESS_CAST_BEGIN
# define YY_IGNORE_USELESS_CAST_BEGIN
# define YY_IGNORE_USELESS_CAST_END
#endif


#define YY_ASSERT(E) ((void) (0 && (E)))

#if !defined yyoverflow

/* The parser invokes alloca or malloc; define the necessary symbols.  */

# ifdef YYSTACK_USE_ALLOCA
#  if YYSTACK_USE_ALLOCA
#   ifdef __GNUC__
#    define YYSTACK_ALLOC __builtin_alloca
#   elif defined __BUILTIN_VA_ARG_INCR
#    include <alloca.h> /* INFRINGES ON USER NAME SPACE */
#   elif defined _AIX
#    define YYSTACK_ALLOC __alloca
#   elif defined _MSC_VER
#    include <malloc.h> /* INFRINGES ON USER NAME SPACE */
#    define alloca _alloca
#   else
#    define YYSTACK_ALLOC alloca
#    if ! defined _ALLOCA_H && ! defined EXIT_SUCCESS
#     include <stdlib.h> /* INFRINGES ON USER NAME SPACE */
      /* Use EXIT_SUCCESS as a witness for stdlib.h.  */
#     ifndef EXIT_SUCCESS
#      define EXIT_SUCCESS 0
#     endif
#    endif
#   endif
#  endif
# endif

# ifdef YYSTACK_ALLOC
   /* Pacify GCC's 'empty if-body' warning.  */
#  define YYSTACK_FREE(Ptr) do { /* empty */; } while (0)
#  ifndef YYSTACK_ALLOC_MAXIMUM
    /* The OS might guarantee only one guard page at the bottom of the stack,
       and a page size can be as small as 4096 bytes.  So we cannot safely
       invoke alloca (N) if N exceeds 4096.  Use a slightly smaller number
       to allow for a few compiler-allocated temporary stack slots.  */
#   define YYSTACK_ALLOC_MAXIMUM 4032 /* reasonable circa 2006 */
#  endif
# else
#  define YYSTACK_ALLOC YYMALLOC
#  define YYSTACK_FREE YYFREE
#  ifndef YYSTACK_ALLOC_MAXIMUM
#   define YYSTACK_ALLOC_MAXIMUM YYSIZE_MAXIMUM
#  endif
#  if (defined __cplusplus && ! defined EXIT_SUCCESS \
       && ! ((defined YYMALLOC || defined malloc) \
             && (defined YYFREE || defined free)))
#   include <stdlib.h> /* INFRINGES ON USER NAME SPACE */
#   ifndef EXIT_SUCCESS
#    define EXIT_SUCCESS 0
#   endif
#  endif
#  ifndef YYMALLOC
#   define YYMALLOC malloc
#   if ! defined malloc && ! defined EXIT_SUCCESS
void *malloc (YYSIZE_T); /* INFRINGES ON USER NAME SPACE */
#   endif
#  endif
#  ifndef YYFREE
#   define YYFREE free
#   if ! defined free && ! defined EXIT_SUCCESS
void free (void *); /* INFRINGES ON USER NAME SPACE */
#   endif
#  endif
# endif
#endif /* !defined yyoverflow */

#if (! defined yyoverflow \
     && (! defined __cplusplus \
         || (defined YYSTYPE_IS_TRIVIAL && YYSTYPE_IS_TRIVIAL)))

/* A type that is properly aligned for any stack member.  */
union yyalloc
{
  yy_state_t yyss_alloc;
  YYSTYPE yyvs_alloc;
};

/* The size of the maximum gap between one aligned stack and the next.  */
# define YYSTACK_GAP_MAXIMUM (YYSIZEOF (union yyalloc) - 1)

/* The size of an array large to enough to hold all stacks, each with
   N elements.  */
# define YYSTACK_BYTES(N) \
     ((N) * (YYSIZEOF (yy_state_t) + YYSIZEOF (YYSTYPE)) \
      + YYSTACK_GAP_MAXIMUM)

# define YYCOPY_NEEDED 1

/* Relocate STACK from its old location to the new one.  The
   local variables YYSIZE and YYSTACKSIZE give the old and new number of
   elements in the stack, and YYPTR gives the new location of the
   stack.  Advance YYPTR to a properly aligned location for the next
   stack.  */
# define YYSTACK_RELOCATE(Stack_alloc, Stack)                           \
    do                                                                  \
      {                                                                 \
        YYPTRDIFF_T yynewbytes;                                         \
        YYCOPY (&yyptr->Stack_alloc, Stack, yysize);                    \
        Stack = &yyptr->Stack_alloc;                                    \
        yynewbytes = yystacksize * YYSIZEOF (*Stack) + YYSTACK_GAP_MAXIMUM; \
        yyptr += yynewbytes / YYSIZEOF (*yyptr);                        \
      }                                                                 \
    while (0)

#endif

#if defined YYCOPY_NEEDED && YYCOPY_NEEDED
/* Copy COUNT objects from SRC to DST.  The source and destination do
   not overlap.  */
# ifndef YYCOPY
#  if defined __GNUC__ && 1 < __GNUC__
#   define YYCOPY(Dst, Src, Count) \
      __builtin_memcpy (Dst, Src, YY_CAST (YYSIZE_T, (Count)) * sizeof (*(Src)))
#  else
#   define YYCOPY(Dst, Src, Count)              \
      do                                        \
        {                                       \
          YYPTRDIFF_T yyi;                      \
          for (yyi = 0; yyi < (Count); yyi++)   \
            (Dst)[yyi] = (Src)[yyi];            \
        }                                       \
      while (0)
#  endif
# endif
#endif /* !YYCOPY_NEEDED */

/* YYFINAL -- State number of the termination state.  */
#define YYFINAL  4
/* YYLAST -- Last index in YYTABLE.  */
#define YYLAST   206

/* YYNTOKENS -- Number of terminals.  */
#define YYNTOKENS  51
/* YYNNTS -- Number of nonterminals.  */
#define YYNNTS  39
/* YYNRULES -- Number of rules.  */
#define YYNRULES  85
/* YYNSTATES -- Number of states.  */
#define YYNSTATES  205

/* YYMAXUTOK -- Last valid token kind.  */
#define YYMAXUTOK   305


/* YYTRANSLATE(TOKEN-NUM) -- Symbol number corresponding to TOKEN-NUM
   as returned by yylex, with out-of-bounds checking.  */
#define YYTRANSLATE(YYX)                                \
  (0 <= (YYX) && (YYX) <= YYMAXUTOK                     \
   ? YY_CAST (yysymbol_kind_t, yytranslate[YYX])        \
   : YYSYMBOL_YYUNDEF)

/* YYTRANSLATE[TOKEN-NUM] -- Symbol number corresponding to TOKEN-NUM
   as returned by yylex.  */
static const yytype_int8 yytranslate[] =
{
       0,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     2,     2,     2,     2,
       2,     2,     2,     2,     2,     2,     1,     2,     3,     4,
       5,     6,     7,     8,     9,    10,    11,    12,    13,    14,
      15,    16,    17,    18,    19,    20,    21,    22,    23,    24,
      25,    26,    27,    28,    29,    30,    31,    32,    33,    34,
      35,    36,    37,    38,    39,    40,    41,    42,    43,    44,
      45,    46,    47,    48,    49,    50
};

#if YYDEBUG
/* YYRLINE[YYN] -- Source line where rule number YYN was defined.  */
static const yytype_int16 yyrline[] =
{
       0,    90,    90,   105,   112,   116,   117,   119,   126,   130,
     138,   142,   147,   154,   161,   168,   172,   179,   186,   190,
     197,   204,   208,   214,   218,   225,   232,   236,   243,   250,
     254,   258,   262,   268,   276,   282,   288,   294,   298,   304,
     309,   388,   399,   403,   408,   415,   424,   433,   440,   444,
     449,   455,   461,   467,   473,   479,   485,   491,   497,   503,
     509,   580,   586,   621,   628,   635,   639,   646,   652,   658,
     664,   670,   676,   682,   688,   694,   722,   723,   725,   752,
     759,   763,   791,   798,   805,   812
};
#endif

/** Accessing symbol of state STATE.  */
#define YY_ACCESSING_SYMBOL(State) YY_CAST (yysymbol_kind_t, yystos[State])

#if YYDEBUG || 0
/* The user-facing name of the symbol whose (internal) number is
   YYSYMBOL.  No bounds checking.  */
static const char *yysymbol_name (yysymbol_kind_t yysymbol) YY_ATTRIBUTE_UNUSED;

/* YYTNAME[SYMBOL-NUM] -- String name of the symbol SYMBOL-NUM.
   First, the terminals, then, starting at YYNTOKENS, nonterminals.  */
static const char *const yytname[] =
{
  "\"end of file\"", "error", "\"invalid token\"", "INT", "CLASS",
  "PUBLIC", "STATIC", "VOID", "MAIN", "STRING", "PRINT", "ASTERISK",
  "EXTENDS", "RETURN", "QUESTIONMARK", "BOOLEAN", "IF", "EQUALTO", "ELSE",
  "DO", "WHILE", "LOGICALAND", "LOGICALOR", "NOTEQUALTO",
  "LESSTHANEQUALTO", "PLUS", "MINUS", "DIVIDE", "DOT", "LENGTH", "COMMA",
  "TRUE", "FALSE", "THIS", "NEW", "EXCLAMATION", "HASHDEFINE",
  "LEFT_BRACE", "RIGHT_BRACE", "SEMICOLON", "RIGHT_PARANTHESIS",
  "LEFT_PARANTHESIS", "INTEGER", "IDENTIFIER", "LEFT_SQUARE",
  "RIGHT_SQUARE", "RIGHT_ARROW", "IMPORT", "FUNCTION", "LESSTHAN",
  "GREATERTHAN", "$accept", "Goal", "Import", "MacroDefinitions",
  "TypeDeclarations", "MainClass", "TypeDeclaration", "ClassDeclaration",
  "ClassExtendsDeclaration", "VarDeclarations", "VarDeclaration",
  "MethodDeclarations", "MethodDeclaration", "Statements",
  "FormalParametersList", "FormalParameterList", "FormalParametersRest",
  "FormalParameter", "FormalParameterRest", "Type", "Statement", "Block",
  "IfStatement", "IfthenStatement", "IfthenElseStatement",
  "PrintStatement", "ExpressionsList", "Expression", "ExpressionList",
  "ExpressionsRest", "ExpressionRest", "PrimaryExpression",
  "MacroDefinition", "MacroDefStatement", "IdentifiersList",
  "MacroDefExpression", "Identifier", "IdentifierList", "IdentifierRest", YY_NULLPTR
};

static const char *
yysymbol_name (yysymbol_kind_t yysymbol)
{
  return yytname[yysymbol];
}
#endif

#define YYPACT_NINF (-95)

#define yypact_value_is_default(Yyn) \
  ((Yyn) == YYPACT_NINF)

#define YYTABLE_NINF (-1)

#define yytable_value_is_error(Yyn) \
  0

/* YYPACT[STATE-NUM] -- Index in YYTABLE of the portion describing
   STATE-NUM.  */
static const yytype_int16 yypact[] =
{
     -36,   -95,    17,   -17,   -95,   -23,    23,   -17,   -95,   -95,
     -95,    -9,   -23,    29,   -95,   -23,    -2,   -23,    57,    29,
     -95,   -95,    27,    33,   -95,    64,    11,   -95,   -95,    18,
     -23,   -95,    68,   -23,   -95,    21,    85,   -95,    33,    63,
      38,     3,    35,    37,    39,    21,    41,    21,   -95,   -95,
     -95,    60,   -95,   -95,   -95,    10,    85,    85,   -95,    53,
      87,    40,   -95,    92,   -95,    51,   -95,    56,   -95,     0,
     -23,   -95,    85,    85,    85,    83,   -95,   -95,    85,    85,
      85,    58,    81,   -95,    84,    -7,   -95,   123,   123,   123,
     123,   123,   123,   123,   123,   -14,   123,    85,    88,     3,
      80,   -23,     3,   -95,   -95,    91,    93,    94,   107,   -95,
     112,   113,   -95,   -95,   114,    85,   120,   -95,    85,    85,
     -95,   -95,   -95,   -95,   -95,   -95,   -95,   -95,   -95,   -95,
     111,   116,   128,   160,     9,   -95,   140,   -23,   -95,   132,
      21,    21,   -95,   134,   144,   158,   131,   -95,   -95,    85,
     -95,   -95,   133,   -95,   -23,   137,   -95,   161,   -95,   -95,
      85,   -95,    85,   -95,   142,   135,   136,     3,    21,   -95,
     148,   -95,   -23,   -95,   149,   -95,   -95,   -23,   -95,   -95,
     150,   151,   162,   -95,   154,   -95,     3,   -95,   183,     6,
     -95,   153,   157,   184,    60,    85,   163,    85,   156,   -95,
     159,   164,   166,   -95,   -95
};

/* YYDEFACT[STATE-NUM] -- Default reduction number in state STATE-NUM.
   Performed when YYTABLE does not specify something else to do.  Zero
   means the default is an error.  */
static const yytype_int8 yydefact[] =
{
       4,     3,     0,     6,     1,     0,     0,     6,    77,    76,
      82,     0,     0,     8,     5,    80,     0,     0,     0,     8,
      10,    11,     0,    85,    79,     0,     0,     2,     7,     0,
       0,    83,     0,     0,    15,    21,     0,    78,    85,     0,
       0,    18,     0,     0,     0,    21,     0,    21,    37,    43,
      42,     0,    68,    69,    71,     0,     0,     0,    67,     0,
      62,    70,    84,     0,    15,    31,    30,     0,    14,     0,
       0,    32,     0,     0,     0,     0,    41,    20,     0,    48,
       0,     0,     0,    74,     0,    70,    81,     0,     0,     0,
       0,     0,     0,     0,     0,     0,     0,    48,     0,    18,
       0,     0,     0,    12,    17,     0,     0,     0,     0,    34,
       0,     0,    65,    47,     0,     0,     0,    75,     0,     0,
      55,    70,    50,    49,    52,    51,    53,    54,    56,    58,
       0,     0,     0,     0,     0,    29,     0,     0,    16,     0,
       0,     0,    35,     0,    63,     0,     0,    73,    61,    48,
      57,    60,     0,    13,     0,     0,    39,    44,    38,    40,
       0,    64,     0,    72,     0,     0,     0,    23,     0,    66,
       0,    59,     0,    33,     0,    22,    26,     0,    45,    36,
       0,     0,    24,    27,     0,    15,     0,    25,     0,    21,
      28,     0,     0,     0,    32,     0,     0,     0,     0,     9,
       0,     0,     0,    46,    19
};

/* YYPGOTO[NTERM-NUM].  */
static const yytype_int16 yypgoto[] =
{
     -95,   -95,   -95,   192,   181,   -95,   -95,   -95,   -95,   -62,
     -95,   103,   -95,   -44,   -95,   -95,   -95,    19,   -95,   -94,
     -69,   -95,   -95,   -95,   -95,   -95,   -93,   -12,   -95,   -95,
     -95,    50,   -95,   -95,   -95,   -95,    -5,   -95,   168
};

/* YYDEFGOTO[NTERM-NUM].  */
static const yytype_uint8 yydefgoto[] =
{
       0,     2,     3,     6,    18,    13,    19,    20,    21,    41,
      68,    69,   104,    46,   174,   175,   182,   176,   187,    70,
      47,    37,    48,    49,    50,   192,   111,   112,   113,   144,
     161,    60,     7,     8,    22,     9,    61,    24,    31
};

/* YYTABLE[YYPACT[STATE-NUM]] -- What to do in state STATE-NUM.  If
   positive, shift that token.  If negative, reduce the rule whose
   number is the opposite.  If YYTABLE_NINF, syntax error.  */
static const yytype_uint8 yytable[] =
{
      11,    75,    99,    77,   132,   102,    65,    16,   137,    65,
      23,     1,    26,    81,   102,   129,    42,     4,    66,     5,
      10,    66,    43,    33,    59,    38,    44,    12,    40,    10,
      51,    42,    15,    17,    97,    25,    71,    43,   103,   118,
      51,    44,    51,    45,    83,    84,    10,   153,    34,    10,
      82,    67,    85,    10,    67,    35,   164,    27,    45,    36,
     106,   107,   108,    30,    10,   105,   110,    29,   114,    32,
      63,   157,   158,   177,    39,    64,    72,    78,    73,    76,
      74,    97,   121,   121,   121,   121,   121,   121,   121,   121,
     130,   121,   177,    86,    71,   100,   136,    71,    87,   178,
      98,    79,   115,   146,    80,   101,   148,    84,    88,    89,
      90,    91,    92,    93,    94,    95,    52,    53,    54,    55,
      56,   109,   116,   189,   117,   135,    57,    58,    10,   133,
     138,    96,   155,   139,   140,    51,    51,   120,   122,   123,
     124,   125,   126,   127,   128,   193,   131,   141,   169,   166,
     170,   142,   149,   143,    52,    53,    54,    55,    56,   145,
     147,   150,    71,    51,   119,    58,    10,   180,   151,   152,
     154,   156,   183,   159,   160,   162,   163,   165,   167,   168,
     172,    71,   171,   198,   194,   200,   173,   179,   185,   181,
     184,   188,   186,   191,   195,   196,   201,   197,   202,    14,
      28,   199,   134,   203,   204,   190,    62
};

static const yytype_uint8 yycheck[] =
{
       5,    45,    64,    47,    97,     5,     3,    12,   102,     3,
      15,    47,    17,     3,     5,    29,    10,     0,    15,    36,
      43,    15,    16,    12,    36,    30,    20,     4,    33,    43,
      35,    10,    41,     4,    41,    37,    41,    16,    38,    46,
      45,    20,    47,    37,    56,    57,    43,    38,    37,    43,
      55,    48,    57,    43,    48,    37,   149,     0,    37,    41,
      72,    73,    74,    30,    43,    70,    78,    40,    80,     5,
       7,   140,   141,   167,     6,    37,    41,    17,    41,    38,
      41,    41,    87,    88,    89,    90,    91,    92,    93,    94,
      95,    96,   186,    40,    99,    44,   101,   102,    11,   168,
       8,    41,    44,   115,    44,    49,   118,   119,    21,    22,
      23,    24,    25,    26,    27,    28,    31,    32,    33,    34,
      35,    38,    41,   185,    40,    45,    41,    42,    43,    41,
      39,    44,   137,    40,    40,   140,   141,    87,    88,    89,
      90,    91,    92,    93,    94,   189,    96,    40,   160,   154,
     162,    39,    41,    40,    31,    32,    33,    34,    35,    45,
      40,    45,   167,   168,    41,    42,    43,   172,    40,     9,
      30,    39,   177,    39,    30,    17,    45,    44,    41,    18,
      45,   186,    40,   195,   189,   197,    50,    39,    37,    40,
      40,    37,    30,    10,    41,    38,    40,    13,    39,     7,
      19,    38,    99,    39,    38,   186,    38
};

/* YYSTOS[STATE-NUM] -- The symbol kind of the accessing symbol of
   state STATE-NUM.  */
static const yytype_int8 yystos[] =
{
       0,    47,    52,    53,     0,    36,    54,    83,    84,    86,
      43,    87,     4,    56,    54,    41,    87,     4,    55,    57,
      58,    59,    85,    87,    88,    37,    87,     0,    55,    40,
      30,    89,     5,    12,    37,    37,    41,    72,    87,     6,
      87,    60,    10,    16,    20,    37,    64,    71,    73,    74,
      75,    87,    31,    32,    33,    34,    35,    41,    42,    78,
      82,    87,    89,     7,    37,     3,    15,    48,    61,    62,
      70,    87,    41,    41,    41,    64,    38,    64,    17,    41,
      44,     3,    87,    78,    78,    87,    40,    11,    21,    22,
      23,    24,    25,    26,    27,    28,    44,    41,     8,    60,
      44,    49,     5,    38,    63,    87,    78,    78,    78,    38,
      78,    77,    78,    79,    78,    44,    41,    40,    46,    41,
      82,    87,    82,    82,    82,    82,    82,    82,    82,    29,
      87,    82,    77,    41,    62,    45,    87,    70,    39,    40,
      40,    40,    39,    40,    80,    45,    78,    40,    78,    41,
      45,    40,     9,    38,    30,    87,    39,    71,    71,    39,
      30,    81,    17,    45,    77,    44,    87,    41,    18,    78,
      78,    40,    45,    50,    65,    66,    68,    70,    71,    39,
      87,    40,    67,    87,    40,    37,    30,    69,    37,    60,
      68,    10,    76,    64,    87,    41,    38,    13,    78,    38,
      78,    40,    39,    39,    38
};

/* YYR1[RULE-NUM] -- Symbol kind of the left-hand side of rule RULE-NUM.  */
static const yytype_int8 yyr1[] =
{
       0,    51,    52,    53,    53,    54,    54,    55,    55,    56,
      57,    57,    58,    59,    60,    60,    61,    62,    62,    63,
      64,    64,    65,    65,    66,    67,    67,    68,    69,    70,
      70,    70,    70,    70,    71,    71,    71,    71,    71,    71,
      71,    72,    73,    73,    74,    75,    76,    77,    77,    78,
      78,    78,    78,    78,    78,    78,    78,    78,    78,    78,
      78,    78,    78,    79,    80,    80,    81,    82,    82,    82,
      82,    82,    82,    82,    82,    82,    83,    83,    84,    85,
      85,    86,    87,    88,    89,    89
};

/* YYR2[RULE-NUM] -- Number of symbols on the right-hand side of rule RULE-NUM.  */
static const yytype_int8 yyr2[] =
{
       0,     2,     5,     1,     0,     2,     0,     2,     0,    17,
       1,     1,     6,     8,     2,     0,     3,     2,     0,    13,
       2,     0,     1,     0,     2,     2,     0,     2,     2,     3,
       1,     1,     1,     6,     3,     4,     7,     1,     5,     5,
       5,     3,     1,     1,     5,     7,     5,     1,     0,     3,
       3,     3,     3,     3,     3,     3,     3,     4,     3,     6,
       4,     4,     1,     2,     2,     0,     2,     1,     1,     1,
       1,     1,     5,     4,     2,     3,     1,     1,     6,     1,
       0,     8,     1,     2,     3,     0
};


enum { YYENOMEM = -2 };

#define yyerrok         (yyerrstatus = 0)
#define yyclearin       (yychar = YYEMPTY)

#define YYACCEPT        goto yyacceptlab
#define YYABORT         goto yyabortlab
#define YYERROR         goto yyerrorlab
#define YYNOMEM         goto yyexhaustedlab


#define YYRECOVERING()  (!!yyerrstatus)

#define YYBACKUP(Token, Value)                                    \
  do                                                              \
    if (yychar == YYEMPTY)                                        \
      {                                                           \
        yychar = (Token);                                         \
        yylval = (Value);                                         \
        YYPOPSTACK (yylen);                                       \
        yystate = *yyssp;                                         \
        goto yybackup;                                            \
      }                                                           \
    else                                                          \
      {                                                           \
        yyerror (YY_("syntax error: cannot back up")); \
        YYERROR;                                                  \
      }                                                           \
  while (0)

/* Backward compatibility with an undocumented macro.
   Use YYerror or YYUNDEF. */
#define YYERRCODE YYUNDEF


/* Enable debugging if requested.  */
#if YYDEBUG

# ifndef YYFPRINTF
#  include <stdio.h> /* INFRINGES ON USER NAME SPACE */
#  define YYFPRINTF fprintf
# endif

# define YYDPRINTF(Args)                        \
do {                                            \
  if (yydebug)                                  \
    YYFPRINTF Args;                             \
} while (0)




# define YY_SYMBOL_PRINT(Title, Kind, Value, Location)                    \
do {                                                                      \
  if (yydebug)                                                            \
    {                                                                     \
      YYFPRINTF (stderr, "%s ", Title);                                   \
      yy_symbol_print (stderr,                                            \
                  Kind, Value); \
      YYFPRINTF (stderr, "\n");                                           \
    }                                                                     \
} while (0)


/*-----------------------------------.
| Print this symbol's value on YYO.  |
`-----------------------------------*/

static void
yy_symbol_value_print (FILE *yyo,
                       yysymbol_kind_t yykind, YYSTYPE const * const yyvaluep)
{
  FILE *yyoutput = yyo;
  YY_USE (yyoutput);
  if (!yyvaluep)
    return;
  YY_IGNORE_MAYBE_UNINITIALIZED_BEGIN
  YY_USE (yykind);
  YY_IGNORE_MAYBE_UNINITIALIZED_END
}


/*---------------------------.
| Print this symbol on YYO.  |
`---------------------------*/

static void
yy_symbol_print (FILE *yyo,
                 yysymbol_kind_t yykind, YYSTYPE const * const yyvaluep)
{
  YYFPRINTF (yyo, "%s %s (",
             yykind < YYNTOKENS ? "token" : "nterm", yysymbol_name (yykind));

  yy_symbol_value_print (yyo, yykind, yyvaluep);
  YYFPRINTF (yyo, ")");
}

/*------------------------------------------------------------------.
| yy_stack_print -- Print the state stack from its BOTTOM up to its |
| TOP (included).                                                   |
`------------------------------------------------------------------*/

static void
yy_stack_print (yy_state_t *yybottom, yy_state_t *yytop)
{
  YYFPRINTF (stderr, "Stack now");
  for (; yybottom <= yytop; yybottom++)
    {
      int yybot = *yybottom;
      YYFPRINTF (stderr, " %d", yybot);
    }
  YYFPRINTF (stderr, "\n");
}

# define YY_STACK_PRINT(Bottom, Top)                            \
do {                                                            \
  if (yydebug)                                                  \
    yy_stack_print ((Bottom), (Top));                           \
} while (0)


/*------------------------------------------------.
| Report that the YYRULE is going to be reduced.  |
`------------------------------------------------*/

static void
yy_reduce_print (yy_state_t *yyssp, YYSTYPE *yyvsp,
                 int yyrule)
{
  int yylno = yyrline[yyrule];
  int yynrhs = yyr2[yyrule];
  int yyi;
  YYFPRINTF (stderr, "Reducing stack by rule %d (line %d):\n",
             yyrule - 1, yylno);
  /* The symbols being reduced.  */
  for (yyi = 0; yyi < yynrhs; yyi++)
    {
      YYFPRINTF (stderr, "   $%d = ", yyi + 1);
      yy_symbol_print (stderr,
                       YY_ACCESSING_SYMBOL (+yyssp[yyi + 1 - yynrhs]),
                       &yyvsp[(yyi + 1) - (yynrhs)]);
      YYFPRINTF (stderr, "\n");
    }
}

# define YY_REDUCE_PRINT(Rule)          \
do {                                    \
  if (yydebug)                          \
    yy_reduce_print (yyssp, yyvsp, Rule); \
} while (0)

/* Nonzero means print parse trace.  It is left uninitialized so that
   multiple parsers can coexist.  */
int yydebug;
#else /* !YYDEBUG */
# define YYDPRINTF(Args) ((void) 0)
# define YY_SYMBOL_PRINT(Title, Kind, Value, Location)
# define YY_STACK_PRINT(Bottom, Top)
# define YY_REDUCE_PRINT(Rule)
#endif /* !YYDEBUG */


/* YYINITDEPTH -- initial size of the parser's stacks.  */
#ifndef YYINITDEPTH
# define YYINITDEPTH 200
#endif

/* YYMAXDEPTH -- maximum size the stacks can grow to (effective only
   if the built-in stack extension method is used).

   Do not make this value too large; the results are undefined if
   YYSTACK_ALLOC_MAXIMUM < YYSTACK_BYTES (YYMAXDEPTH)
   evaluated with infinite-precision integer arithmetic.  */

#ifndef YYMAXDEPTH
# define YYMAXDEPTH 10000
#endif






/*-----------------------------------------------.
| Release the memory associated to this symbol.  |
`-----------------------------------------------*/

static void
yydestruct (const char *yymsg,
            yysymbol_kind_t yykind, YYSTYPE *yyvaluep)
{
  YY_USE (yyvaluep);
  if (!yymsg)
    yymsg = "Deleting";
  YY_SYMBOL_PRINT (yymsg, yykind, yyvaluep, yylocationp);

  YY_IGNORE_MAYBE_UNINITIALIZED_BEGIN
  YY_USE (yykind);
  YY_IGNORE_MAYBE_UNINITIALIZED_END
}


/* Lookahead token kind.  */
int yychar;

/* The semantic value of the lookahead symbol.  */
YYSTYPE yylval;
/* Number of syntax errors so far.  */
int yynerrs;




/*----------.
| yyparse.  |
`----------*/

int
yyparse (void)
{
    yy_state_fast_t yystate = 0;
    /* Number of tokens to shift before error messages enabled.  */
    int yyerrstatus = 0;

    /* Refer to the stacks through separate pointers, to allow yyoverflow
       to reallocate them elsewhere.  */

    /* Their size.  */
    YYPTRDIFF_T yystacksize = YYINITDEPTH;

    /* The state stack: array, bottom, top.  */
    yy_state_t yyssa[YYINITDEPTH];
    yy_state_t *yyss = yyssa;
    yy_state_t *yyssp = yyss;

    /* The semantic value stack: array, bottom, top.  */
    YYSTYPE yyvsa[YYINITDEPTH];
    YYSTYPE *yyvs = yyvsa;
    YYSTYPE *yyvsp = yyvs;

  int yyn;
  /* The return value of yyparse.  */
  int yyresult;
  /* Lookahead symbol kind.  */
  yysymbol_kind_t yytoken = YYSYMBOL_YYEMPTY;
  /* The variables used to return semantic value and location from the
     action routines.  */
  YYSTYPE yyval;



#define YYPOPSTACK(N)   (yyvsp -= (N), yyssp -= (N))

  /* The number of symbols on the RHS of the reduced rule.
     Keep to zero when no symbol should be popped.  */
  int yylen = 0;

  YYDPRINTF ((stderr, "Starting parse\n"));

  yychar = YYEMPTY; /* Cause a token to be read.  */

  goto yysetstate;


/*------------------------------------------------------------.
| yynewstate -- push a new state, which is found in yystate.  |
`------------------------------------------------------------*/
yynewstate:
  /* In all cases, when you get here, the value and location stacks
     have just been pushed.  So pushing a state here evens the stacks.  */
  yyssp++;


/*--------------------------------------------------------------------.
| yysetstate -- set current state (the top of the stack) to yystate.  |
`--------------------------------------------------------------------*/
yysetstate:
  YYDPRINTF ((stderr, "Entering state %d\n", yystate));
  YY_ASSERT (0 <= yystate && yystate < YYNSTATES);
  YY_IGNORE_USELESS_CAST_BEGIN
  *yyssp = YY_CAST (yy_state_t, yystate);
  YY_IGNORE_USELESS_CAST_END
  YY_STACK_PRINT (yyss, yyssp);

  if (yyss + yystacksize - 1 <= yyssp)
#if !defined yyoverflow && !defined YYSTACK_RELOCATE
    YYNOMEM;
#else
    {
      /* Get the current used size of the three stacks, in elements.  */
      YYPTRDIFF_T yysize = yyssp - yyss + 1;

# if defined yyoverflow
      {
        /* Give user a chance to reallocate the stack.  Use copies of
           these so that the &'s don't force the real ones into
           memory.  */
        yy_state_t *yyss1 = yyss;
        YYSTYPE *yyvs1 = yyvs;

        /* Each stack pointer address is followed by the size of the
           data in use in that stack, in bytes.  This used to be a
           conditional around just the two extra args, but that might
           be undefined if yyoverflow is a macro.  */
        yyoverflow (YY_("memory exhausted"),
                    &yyss1, yysize * YYSIZEOF (*yyssp),
                    &yyvs1, yysize * YYSIZEOF (*yyvsp),
                    &yystacksize);
        yyss = yyss1;
        yyvs = yyvs1;
      }
# else /* defined YYSTACK_RELOCATE */
      /* Extend the stack our own way.  */
      if (YYMAXDEPTH <= yystacksize)
        YYNOMEM;
      yystacksize *= 2;
      if (YYMAXDEPTH < yystacksize)
        yystacksize = YYMAXDEPTH;

      {
        yy_state_t *yyss1 = yyss;
        union yyalloc *yyptr =
          YY_CAST (union yyalloc *,
                   YYSTACK_ALLOC (YY_CAST (YYSIZE_T, YYSTACK_BYTES (yystacksize))));
        if (! yyptr)
          YYNOMEM;
        YYSTACK_RELOCATE (yyss_alloc, yyss);
        YYSTACK_RELOCATE (yyvs_alloc, yyvs);
#  undef YYSTACK_RELOCATE
        if (yyss1 != yyssa)
          YYSTACK_FREE (yyss1);
      }
# endif

      yyssp = yyss + yysize - 1;
      yyvsp = yyvs + yysize - 1;

      YY_IGNORE_USELESS_CAST_BEGIN
      YYDPRINTF ((stderr, "Stack size increased to %ld\n",
                  YY_CAST (long, yystacksize)));
      YY_IGNORE_USELESS_CAST_END

      if (yyss + yystacksize - 1 <= yyssp)
        YYABORT;
    }
#endif /* !defined yyoverflow && !defined YYSTACK_RELOCATE */


  if (yystate == YYFINAL)
    YYACCEPT;

  goto yybackup;


/*-----------.
| yybackup.  |
`-----------*/
yybackup:
  /* Do appropriate processing given the current state.  Read a
     lookahead token if we need one and don't already have one.  */

  /* First try to decide what to do without reference to lookahead token.  */
  yyn = yypact[yystate];
  if (yypact_value_is_default (yyn))
    goto yydefault;

  /* Not known => get a lookahead token if don't already have one.  */

  /* YYCHAR is either empty, or end-of-input, or a valid lookahead.  */
  if (yychar == YYEMPTY)
    {
      YYDPRINTF ((stderr, "Reading a token\n"));
      yychar = yylex ();
    }

  if (yychar <= YYEOF)
    {
      yychar = YYEOF;
      yytoken = YYSYMBOL_YYEOF;
      YYDPRINTF ((stderr, "Now at end of input.\n"));
    }
  else if (yychar == YYerror)
    {
      /* The scanner already issued an error message, process directly
         to error recovery.  But do not keep the error token as
         lookahead, it is too special and may lead us to an endless
         loop in error recovery. */
      yychar = YYUNDEF;
      yytoken = YYSYMBOL_YYerror;
      goto yyerrlab1;
    }
  else
    {
      yytoken = YYTRANSLATE (yychar);
      YY_SYMBOL_PRINT ("Next token is", yytoken, &yylval, &yylloc);
    }

  /* If the proper action on seeing token YYTOKEN is to reduce or to
     detect an error, take that action.  */
  yyn += yytoken;
  if (yyn < 0 || YYLAST < yyn || yycheck[yyn] != yytoken)
    goto yydefault;
  yyn = yytable[yyn];
  if (yyn <= 0)
    {
      if (yytable_value_is_error (yyn))
        goto yyerrlab;
      yyn = -yyn;
      goto yyreduce;
    }

  /* Count tokens shifted since error; after three, turn off error
     status.  */
  if (yyerrstatus)
    yyerrstatus--;

  /* Shift the lookahead token.  */
  YY_SYMBOL_PRINT ("Shifting", yytoken, &yylval, &yylloc);
  yystate = yyn;
  YY_IGNORE_MAYBE_UNINITIALIZED_BEGIN
  *++yyvsp = yylval;
  YY_IGNORE_MAYBE_UNINITIALIZED_END

  /* Discard the shifted token.  */
  yychar = YYEMPTY;
  goto yynewstate;


/*-----------------------------------------------------------.
| yydefault -- do the default action for the current state.  |
`-----------------------------------------------------------*/
yydefault:
  yyn = yydefact[yystate];
  if (yyn == 0)
    goto yyerrlab;
  goto yyreduce;


/*-----------------------------.
| yyreduce -- do a reduction.  |
`-----------------------------*/
yyreduce:
  /* yyn is the number of a rule to reduce with.  */
  yylen = yyr2[yyn];

  /* If YYLEN is nonzero, implement the default value of the action:
     '$$ = $1'.

     Otherwise, the following line sets YYVAL to garbage.
     This behavior is undocumented and Bison
     users should not rely upon it.  Assigning to YYVAL
     unconditionally makes the parser a bit smaller, and it avoids a
     GCC warning that YYVAL may be used uninitialized.  */
  yyval = yyvsp[1-yylen];


  YY_REDUCE_PRINT (yyn);
  switch (yyn)
    {
  case 2: /* Goal: Import MacroDefinitions MainClass TypeDeclarations $end  */
#line 90 "parser.y"
                                                               {cout<<(yyvsp[-4].val)<<(yyvsp[-2].val)<<(yyvsp[-1].val);}
#line 1299 "parser.tab.c"
    break;

  case 3: /* Import: IMPORT  */
#line 106 "parser.y"
{
   stringstream ss;
   ss <<"import java.util.function.Function;"<< "\n";
   (yyval.val)=strdup(ss.str().c_str());
}
#line 1309 "parser.tab.c"
    break;

  case 4: /* Import: %empty  */
#line 112 "parser.y"
   {
       (yyval.val)=strdup("");
   }
#line 1317 "parser.tab.c"
    break;

  case 7: /* TypeDeclarations: TypeDeclaration TypeDeclarations  */
#line 120 "parser.y"
{
   stringstream ss;
   ss << (yyvsp[-1].val) << (yyvsp[0].val);
   (yyval.val)=strdup(ss.str().c_str());
}
#line 1327 "parser.tab.c"
    break;

  case 8: /* TypeDeclarations: %empty  */
#line 126 "parser.y"
   {
       (yyval.val)=strdup("");
   }
#line 1335 "parser.tab.c"
    break;

  case 9: /* MainClass: CLASS Identifier LEFT_BRACE PUBLIC STATIC VOID MAIN LEFT_PARANTHESIS STRING LEFT_SQUARE RIGHT_SQUARE Identifier RIGHT_PARANTHESIS LEFT_BRACE PrintStatement RIGHT_BRACE RIGHT_BRACE  */
#line 131 "parser.y"
   {
       stringstream ss;
       ss << "class "<<(yyvsp[-15].val)<<" {\npublic static void main (String [] "<<(yyvsp[-5].val)<<") {\n" <<(yyvsp[-2].val) << "}\n}\n";
       (yyval.val)=strdup(ss.str().c_str());
   }
#line 1345 "parser.tab.c"
    break;

  case 10: /* TypeDeclaration: ClassDeclaration  */
#line 139 "parser.y"
{
   (yyval.val)=(yyvsp[0].val);
}
#line 1353 "parser.tab.c"
    break;

  case 11: /* TypeDeclaration: ClassExtendsDeclaration  */
#line 143 "parser.y"
   {
    (yyval.val)=(yyvsp[0].val);
   }
#line 1361 "parser.tab.c"
    break;

  case 12: /* ClassDeclaration: CLASS Identifier LEFT_BRACE VarDeclarations MethodDeclarations RIGHT_BRACE  */
#line 148 "parser.y"
{
   stringstream ss;
   ss << "class "<<(yyvsp[-4].val)<<" {\n" <<(yyvsp[-2].val) <<" "<<(yyvsp[-1].val) << "}\n";
   (yyval.val)=strdup(ss.str().c_str());
}
#line 1371 "parser.tab.c"
    break;

  case 13: /* ClassExtendsDeclaration: CLASS Identifier EXTENDS Identifier LEFT_BRACE VarDeclarations MethodDeclarations RIGHT_BRACE  */
#line 155 "parser.y"
{
   stringstream ss;
   ss << "class "<<(yyvsp[-6].val)<<" extends "<<(yyvsp[-4].val)<<" {\n" <<(yyvsp[-2].val) <<" "<<(yyvsp[-1].val) << "}\n";
   (yyval.val)=strdup(ss.str().c_str());
}
#line 1381 "parser.tab.c"
    break;

  case 14: /* VarDeclarations: VarDeclarations VarDeclaration  */
#line 162 "parser.y"
{
   stringstream ss;
   ss << (yyvsp[-1].val)<<" "<<(yyvsp[0].val);
   (yyval.val)=strdup(ss.str().c_str());
}
#line 1391 "parser.tab.c"
    break;

  case 15: /* VarDeclarations: %empty  */
#line 168 "parser.y"
   {
       (yyval.val)=strdup("");
   }
#line 1399 "parser.tab.c"
    break;

  case 16: /* VarDeclaration: Type Identifier SEMICOLON  */
#line 173 "parser.y"
{
   stringstream ss;
   ss << (yyvsp[-2].val) << " " << (yyvsp[-1].val) << ";\n";
   (yyval.val)=strdup(ss.str().c_str());
}
#line 1409 "parser.tab.c"
    break;

  case 17: /* MethodDeclarations: MethodDeclarations MethodDeclaration  */
#line 180 "parser.y"
{
   stringstream ss;
   ss << (yyvsp[-1].val) << (yyvsp[0].val);
   (yyval.val)=strdup(ss.str().c_str());
}
#line 1419 "parser.tab.c"
    break;

  case 18: /* MethodDeclarations: %empty  */
#line 186 "parser.y"
   {
       (yyval.val)=strdup("");
   }
#line 1427 "parser.tab.c"
    break;

  case 19: /* MethodDeclaration: PUBLIC Type Identifier LEFT_PARANTHESIS FormalParametersList RIGHT_PARANTHESIS LEFT_BRACE VarDeclarations Statements RETURN Expression SEMICOLON RIGHT_BRACE  */
#line 191 "parser.y"
{
   stringstream ss;
   ss << "public " << (yyvsp[-11].val) << " " << (yyvsp[-10].val) << "(" << (yyvsp[-8].val) << ") {\n" << (yyvsp[-5].val) << (yyvsp[-4].val) << "return " << (yyvsp[-2].val) << ";\n}\n";
   (yyval.val)=strdup(ss.str().c_str());
}
#line 1437 "parser.tab.c"
    break;

  case 20: /* Statements: Statement Statements  */
#line 198 "parser.y"
{
   stringstream ss;
   ss << (yyvsp[-1].val) << (yyvsp[0].val);
   (yyval.val)=strdup(ss.str().c_str());
}
#line 1447 "parser.tab.c"
    break;

  case 21: /* Statements: %empty  */
#line 204 "parser.y"
   {
       (yyval.val)=strdup("");
   }
#line 1455 "parser.tab.c"
    break;

  case 22: /* FormalParametersList: FormalParameterList  */
#line 208 "parser.y"
                                        {
   stringstream ss;
   ss << (yyvsp[0].val);
   (yyval.val)=strdup(ss.str().c_str());
}
#line 1465 "parser.tab.c"
    break;

  case 23: /* FormalParametersList: %empty  */
#line 214 "parser.y"
   {
       (yyval.val)=strdup("");
   }
#line 1473 "parser.tab.c"
    break;

  case 24: /* FormalParameterList: FormalParameter FormalParametersRest  */
#line 219 "parser.y"
{
   stringstream ss;
   ss << (yyvsp[-1].val) << (yyvsp[0].val);
   (yyval.val)=strdup(ss.str().c_str());
}
#line 1483 "parser.tab.c"
    break;

  case 25: /* FormalParametersRest: FormalParametersRest FormalParameterRest  */
#line 226 "parser.y"
{
   stringstream ss;
   ss << (yyvsp[-1].val) << (yyvsp[0].val);
   (yyval.val)=strdup(ss.str().c_str());
}
#line 1493 "parser.tab.c"
    break;

  case 26: /* FormalParametersRest: %empty  */
#line 232 "parser.y"
   {
       (yyval.val)=strdup("");
   }
#line 1501 "parser.tab.c"
    break;

  case 27: /* FormalParameter: Type Identifier  */
#line 237 "parser.y"
{
   stringstream ss;
   ss << (yyvsp[-1].val) << " " << (yyvsp[0].val);
   (yyval.val)=strdup(ss.str().c_str());
}
#line 1511 "parser.tab.c"
    break;

  case 28: /* FormalParameterRest: COMMA FormalParameter  */
#line 244 "parser.y"
{
   stringstream ss;
   ss << ", " << (yyvsp[0].val);
   (yyval.val)=strdup(ss.str().c_str());
}
#line 1521 "parser.tab.c"
    break;

  case 29: /* Type: INT LEFT_SQUARE RIGHT_SQUARE  */
#line 251 "parser.y"
{
   (yyval.val)=strdup("int[] ");
}
#line 1529 "parser.tab.c"
    break;

  case 30: /* Type: BOOLEAN  */
#line 255 "parser.y"
   {
       (yyval.val)=strdup("boolean ");
   }
#line 1537 "parser.tab.c"
    break;

  case 31: /* Type: INT  */
#line 259 "parser.y"
   {
       (yyval.val)=strdup("int ");
   }
#line 1545 "parser.tab.c"
    break;

  case 32: /* Type: Identifier  */
#line 263 "parser.y"
   {
       stringstream ss;
       ss << (yyvsp[0].val)<<" ";
       (yyval.val)=strdup(ss.str().c_str());
   }
#line 1555 "parser.tab.c"
    break;

  case 33: /* Type: FUNCTION LESSTHAN Identifier COMMA Identifier GREATERTHAN  */
#line 269 "parser.y"
   {
       stringstream ss;
       ss << "Function<" << (yyvsp[-3].val) << ", " << (yyvsp[-1].val) << "> ";
       (yyval.val)=strdup(ss.str().c_str());
   }
#line 1565 "parser.tab.c"
    break;

  case 34: /* Statement: LEFT_BRACE Statements RIGHT_BRACE  */
#line 277 "parser.y"
{
   stringstream ss;
   ss << "{\n" << (yyvsp[-1].val) << "}\n";
   (yyval.val)=strdup(ss.str().c_str());
}
#line 1575 "parser.tab.c"
    break;

  case 35: /* Statement: Identifier EQUALTO Expression SEMICOLON  */
#line 283 "parser.y"
   {
       stringstream ss;
       ss << (yyvsp[-3].val) << " = " << (yyvsp[-1].val) << ";\n";
       (yyval.val)=strdup(ss.str().c_str());
   }
#line 1585 "parser.tab.c"
    break;

  case 36: /* Statement: Identifier LEFT_SQUARE Expression RIGHT_SQUARE EQUALTO Expression SEMICOLON  */
#line 289 "parser.y"
   {
       stringstream ss;
       ss << (yyvsp[-6].val) << "[" << (yyvsp[-4].val) << "] = " << (yyvsp[-1].val) << ";\n";
       (yyval.val)=strdup(ss.str().c_str());
   }
#line 1595 "parser.tab.c"
    break;

  case 37: /* Statement: IfStatement  */
#line 295 "parser.y"
   {
       (yyval.val)=(yyvsp[0].val);
   }
#line 1603 "parser.tab.c"
    break;

  case 38: /* Statement: WHILE LEFT_PARANTHESIS Expression RIGHT_PARANTHESIS Statement  */
#line 299 "parser.y"
   {
       stringstream ss;
       ss << "while(" << (yyvsp[-2].val) << ") " << (yyvsp[0].val) << "\n";
       (yyval.val)=strdup(ss.str().c_str());
   }
#line 1613 "parser.tab.c"
    break;

  case 39: /* Statement: PRINT LEFT_PARANTHESIS Expression RIGHT_PARANTHESIS SEMICOLON  */
#line 304 "parser.y"
                                                                   {
       stringstream ss;
       ss << "System.out.println(" << (yyvsp[-2].val) << ");\n";
       (yyval.val)=strdup(ss.str().c_str());
   }
#line 1623 "parser.tab.c"
    break;

  case 40: /* Statement: Identifier LEFT_PARANTHESIS ExpressionsList RIGHT_PARANTHESIS SEMICOLON  */
#line 310 "parser.y"
   {
      stringstream ss;
       //cout<<string(strdup($1))<<"\n";
       vector <string> args;
       string x="";
       for(int i=0;i<strlen((yyvsp[-2].val));i++)
       {
           if((yyvsp[-2].val)[i]==',')
           {
               args.push_back(x);
               x="";
           }
           else if((yyvsp[-2].val)[i]!=' ')
           {
               x+=((yyvsp[-2].val)[i]);
           }
       }
       if(x.length()>0)
           args.push_back(x);
        
        if(macro_type[string(strdup((yyvsp[-4].val)))]==0)
        {
            yyerror("");;
            //cout<<"NOT A MACRO\n";
            //exit(0);
        }
        if(macro_args_stmt.find(string(strdup((yyvsp[-4].val))))==macro_args_stmt.end())
        {
            yyerror("");
            
        }
            vector<string> m_args=macro_args_stmt[string(strdup((yyvsp[-4].val)))];
             if(m_args.size()!=args.size())
            {
                yyerror("");
                //cout<<"MISMATCH\n";
                //exit(0);
            }
                string m_body=macros_body_stmt[string(strdup((yyvsp[-4].val)))];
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

            (yyval.val)=strdup(ss.str().c_str());
        }
#line 1703 "parser.tab.c"
    break;

  case 41: /* Block: LEFT_BRACE Statements RIGHT_BRACE  */
#line 389 "parser.y"
   {
       stringstream ss;
       ss << "{\n" << (yyvsp[-1].val) << "}\n";
       (yyval.val)=strdup(ss.str().c_str());
   }
#line 1713 "parser.tab.c"
    break;

  case 42: /* IfStatement: IfthenElseStatement  */
#line 400 "parser.y"
{
   (yyval.val)=(yyvsp[0].val);
}
#line 1721 "parser.tab.c"
    break;

  case 43: /* IfStatement: IfthenStatement  */
#line 404 "parser.y"
   {
   (yyval.val)=(yyvsp[0].val);
   }
#line 1729 "parser.tab.c"
    break;

  case 44: /* IfthenStatement: IF LEFT_PARANTHESIS Expression RIGHT_PARANTHESIS Statement  */
#line 409 "parser.y"
{
   stringstream ss;
   ss << "if(" << (yyvsp[-2].val) << ") " << (yyvsp[0].val) << "\n";
   (yyval.val)=strdup(ss.str().c_str());
}
#line 1739 "parser.tab.c"
    break;

  case 45: /* IfthenElseStatement: IF LEFT_PARANTHESIS Expression RIGHT_PARANTHESIS Statement ELSE Statement  */
#line 416 "parser.y"
{
   stringstream ss;
   ss << "if(" << (yyvsp[-4].val) << ") " << (yyvsp[-2].val) << " else " << (yyvsp[0].val) << "\n";
   (yyval.val)=strdup(ss.str().c_str());
}
#line 1749 "parser.tab.c"
    break;

  case 46: /* PrintStatement: PRINT LEFT_PARANTHESIS Expression RIGHT_PARANTHESIS SEMICOLON  */
#line 425 "parser.y"
{
   stringstream ss;
   ss << "System.out.println(" << (yyvsp[-2].val) << ");\n";
   (yyval.val)=strdup(ss.str().c_str());
}
#line 1759 "parser.tab.c"
    break;

  case 47: /* ExpressionsList: ExpressionList  */
#line 434 "parser.y"
{
   stringstream ss;
   ss << (yyvsp[0].val);
   (yyval.val)=strdup(ss.str().c_str());
}
#line 1769 "parser.tab.c"
    break;

  case 48: /* ExpressionsList: %empty  */
#line 440 "parser.y"
   {
       (yyval.val)=strdup("");
   }
#line 1777 "parser.tab.c"
    break;

  case 49: /* Expression: PrimaryExpression LOGICALOR PrimaryExpression  */
#line 444 "parser.y"
                                                         {
   stringstream ss;
   ss << (yyvsp[-2].val) << " || " << (yyvsp[0].val);
   (yyval.val)=strdup(ss.str().c_str());
}
#line 1787 "parser.tab.c"
    break;

  case 50: /* Expression: PrimaryExpression LOGICALAND PrimaryExpression  */
#line 450 "parser.y"
   {
   stringstream ss;
   ss << (yyvsp[-2].val) << " && " << (yyvsp[0].val);
   (yyval.val)=strdup(ss.str().c_str());
   }
#line 1797 "parser.tab.c"
    break;

  case 51: /* Expression: PrimaryExpression LESSTHANEQUALTO PrimaryExpression  */
#line 456 "parser.y"
   {
       stringstream ss;
       ss << (yyvsp[-2].val) << " <= " << (yyvsp[0].val);
       (yyval.val)=strdup(ss.str().c_str());
   }
#line 1807 "parser.tab.c"
    break;

  case 52: /* Expression: PrimaryExpression NOTEQUALTO PrimaryExpression  */
#line 462 "parser.y"
   {
       stringstream ss;
       ss << (yyvsp[-2].val) << " != " << (yyvsp[0].val);
       (yyval.val)=strdup(ss.str().c_str());
   }
#line 1817 "parser.tab.c"
    break;

  case 53: /* Expression: PrimaryExpression PLUS PrimaryExpression  */
#line 468 "parser.y"
   {
       stringstream ss;
       ss << (yyvsp[-2].val) << " + " << (yyvsp[0].val);
       (yyval.val)=strdup(ss.str().c_str());
   }
#line 1827 "parser.tab.c"
    break;

  case 54: /* Expression: PrimaryExpression MINUS PrimaryExpression  */
#line 474 "parser.y"
   {
       stringstream ss;
       ss << (yyvsp[-2].val) << " - " << (yyvsp[0].val);
       (yyval.val)=strdup(ss.str().c_str());
   }
#line 1837 "parser.tab.c"
    break;

  case 55: /* Expression: PrimaryExpression ASTERISK PrimaryExpression  */
#line 480 "parser.y"
   {
       stringstream ss;
       ss << (yyvsp[-2].val) << " * " << (yyvsp[0].val);
       (yyval.val)=strdup(ss.str().c_str());
   }
#line 1847 "parser.tab.c"
    break;

  case 56: /* Expression: PrimaryExpression DIVIDE PrimaryExpression  */
#line 486 "parser.y"
   {
       stringstream ss;
       ss << (yyvsp[-2].val) << " / " << (yyvsp[0].val);
       (yyval.val)=strdup(ss.str().c_str());
   }
#line 1857 "parser.tab.c"
    break;

  case 57: /* Expression: PrimaryExpression LEFT_SQUARE PrimaryExpression RIGHT_SQUARE  */
#line 492 "parser.y"
   {
       stringstream ss;
       ss << (yyvsp[-3].val) << "[" << (yyvsp[-1].val) << "]";
       (yyval.val)=strdup(ss.str().c_str());
   }
#line 1867 "parser.tab.c"
    break;

  case 58: /* Expression: PrimaryExpression DOT LENGTH  */
#line 498 "parser.y"
   {
       stringstream ss;
       ss << (yyvsp[-2].val) << ".length";
       (yyval.val)=strdup(ss.str().c_str());
   }
#line 1877 "parser.tab.c"
    break;

  case 59: /* Expression: PrimaryExpression DOT Identifier LEFT_PARANTHESIS ExpressionsList RIGHT_PARANTHESIS  */
#line 504 "parser.y"
   {
       stringstream ss;
       ss << (yyvsp[-5].val) << "." << (yyvsp[-3].val) << "(" << (yyvsp[-1].val) << ")";
       (yyval.val)=strdup(ss.str().c_str());
   }
#line 1887 "parser.tab.c"
    break;

  case 60: /* Expression: Identifier LEFT_PARANTHESIS ExpressionsList RIGHT_PARANTHESIS  */
#line 510 "parser.y"
   {
       stringstream ss;
       //cout<<string(strdup($1))<<"\n";
       vector <string> args;
       string p=string(strdup((yyvsp[-1].val)));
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


          if(macro_args_exp.find(string(strdup((yyvsp[-3].val))))==macro_args_exp.end())
        {
            yyerror("");
            
        }
        if(macro_type[string(strdup((yyvsp[-3].val)))]==1)
        {
            yyerror("");
            //cout<<"NOT A MACRO\n";
            //exit(0);
        }
        
      
            vector<string> m_args=macro_args_exp[string(strdup((yyvsp[-3].val)))];
            if(m_args.size()!=args.size())
            {
                yyerror("");
                //cout<<"MISMATCH\n";
                //exit(0);
            }
                string m_body=macros_body_exp[string(strdup((yyvsp[-3].val)))];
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
                (yyval.val)=strdup(ss.str().c_str());
           
        }
#line 1962 "parser.tab.c"
    break;

  case 61: /* Expression: LEFT_PARANTHESIS Identifier RIGHT_ARROW Expression  */
#line 581 "parser.y"
   {
       stringstream ss;
       ss << "(" << (yyvsp[-2].val) << ") -> " << (yyvsp[0].val);
       (yyval.val)=strdup(ss.str().c_str());
   }
#line 1972 "parser.tab.c"
    break;

  case 62: /* Expression: PrimaryExpression  */
#line 587 "parser.y"
   {
       stringstream ss;
       ss << (yyvsp[0].val);
       (yyval.val)=strdup(ss.str().c_str());
   }
#line 1982 "parser.tab.c"
    break;

  case 63: /* ExpressionList: Expression ExpressionsRest  */
#line 622 "parser.y"
{
   stringstream ss;
   ss << (yyvsp[-1].val) << (yyvsp[0].val);
   (yyval.val)=strdup(ss.str().c_str());
}
#line 1992 "parser.tab.c"
    break;

  case 64: /* ExpressionsRest: ExpressionsRest ExpressionRest  */
#line 629 "parser.y"
{
   stringstream ss;
   ss << (yyvsp[-1].val) << (yyvsp[0].val);
   (yyval.val)=strdup(ss.str().c_str());
}
#line 2002 "parser.tab.c"
    break;

  case 65: /* ExpressionsRest: %empty  */
#line 635 "parser.y"
   {
       (yyval.val)=strdup("");
   }
#line 2010 "parser.tab.c"
    break;

  case 66: /* ExpressionRest: COMMA Expression  */
#line 640 "parser.y"
{
   stringstream ss;
   ss << ", " << (yyvsp[0].val);
   (yyval.val)=strdup(ss.str().c_str());
}
#line 2020 "parser.tab.c"
    break;

  case 67: /* PrimaryExpression: INTEGER  */
#line 647 "parser.y"
{
   stringstream ss;
   ss << (yyvsp[0].val)<<" ";
   (yyval.val)=strdup(ss.str().c_str());
}
#line 2030 "parser.tab.c"
    break;

  case 68: /* PrimaryExpression: TRUE  */
#line 653 "parser.y"
   {
   stringstream ss;
   ss << "true ";
   (yyval.val)=strdup(ss.str().c_str());
   }
#line 2040 "parser.tab.c"
    break;

  case 69: /* PrimaryExpression: FALSE  */
#line 659 "parser.y"
   {
   stringstream ss;
   ss << "false ";
   (yyval.val)=strdup(ss.str().c_str());
   }
#line 2050 "parser.tab.c"
    break;

  case 70: /* PrimaryExpression: Identifier  */
#line 665 "parser.y"
   {
   stringstream ss;
   ss << (yyvsp[0].val)<<" ";
   (yyval.val)=strdup(ss.str().c_str());
   }
#line 2060 "parser.tab.c"
    break;

  case 71: /* PrimaryExpression: THIS  */
#line 671 "parser.y"
   {
   stringstream ss;
   ss << "this ";
   (yyval.val)=strdup(ss.str().c_str());
   }
#line 2070 "parser.tab.c"
    break;

  case 72: /* PrimaryExpression: NEW INT LEFT_SQUARE Expression RIGHT_SQUARE  */
#line 677 "parser.y"
   {
       stringstream ss;
       ss << "new int[" << (yyvsp[-1].val) << "]";
       (yyval.val)=strdup(ss.str().c_str());
   }
#line 2080 "parser.tab.c"
    break;

  case 73: /* PrimaryExpression: NEW Identifier LEFT_PARANTHESIS RIGHT_PARANTHESIS  */
#line 683 "parser.y"
   {
       stringstream ss;
       ss << "new " << (yyvsp[-2].val) << "()";
       (yyval.val)=strdup(ss.str().c_str());
   }
#line 2090 "parser.tab.c"
    break;

  case 74: /* PrimaryExpression: EXCLAMATION Expression  */
#line 689 "parser.y"
   {
       stringstream ss;
       ss << "!" << (yyvsp[0].val);
       (yyval.val)=strdup(ss.str().c_str());
   }
#line 2100 "parser.tab.c"
    break;

  case 75: /* PrimaryExpression: LEFT_PARANTHESIS Expression RIGHT_PARANTHESIS  */
#line 695 "parser.y"
   {
       stringstream ss;
       ss << "(" << (yyvsp[-1].val) << ")";
       (yyval.val)=strdup(ss.str().c_str());
   }
#line 2110 "parser.tab.c"
    break;

  case 78: /* MacroDefStatement: HASHDEFINE Identifier LEFT_PARANTHESIS IdentifiersList RIGHT_PARANTHESIS Block  */
#line 726 "parser.y"
{
    

   macros_body_stmt[string(strdup((yyvsp[-4].val)))]=string((yyvsp[0].val));
    vector<string> args;
    string args_str=string((yyvsp[-2].val));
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

    macro_args_stmt[string(strdup((yyvsp[-4].val)))]=args;
    macro_type[string(strdup((yyvsp[-4].val)))]=1; //statement
}
#line 2140 "parser.tab.c"
    break;

  case 79: /* IdentifiersList: IdentifierList  */
#line 753 "parser.y"
{
   stringstream ss;
   ss << (yyvsp[0].val);
   (yyval.val)=strdup(ss.str().c_str());
}
#line 2150 "parser.tab.c"
    break;

  case 80: /* IdentifiersList: %empty  */
#line 759 "parser.y"
   {
       (yyval.val)=strdup("");
   }
#line 2158 "parser.tab.c"
    break;

  case 81: /* MacroDefExpression: HASHDEFINE Identifier LEFT_PARANTHESIS IdentifiersList RIGHT_PARANTHESIS LEFT_PARANTHESIS Expression RIGHT_PARANTHESIS  */
#line 764 "parser.y"
{
   string m_nm=string((yyvsp[-6].val));
   string m_args=string((yyvsp[-4].val));
   string m_body=string((yyvsp[-1].val));
   macros_body_exp[(m_nm)]=m_body;
   vector<string> args;
    string args_str=string((yyvsp[-4].val));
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
#line 2189 "parser.tab.c"
    break;

  case 82: /* Identifier: IDENTIFIER  */
#line 792 "parser.y"
{
    (yyval.val)=(yyvsp[0].val);
    string x=string(strdup((yyvsp[0].val)));
    iden.insert(x);

}
#line 2200 "parser.tab.c"
    break;

  case 83: /* IdentifierList: Identifier IdentifierRest  */
#line 799 "parser.y"
{
   stringstream ss;
   ss << (yyvsp[-1].val) << (yyvsp[0].val);
   (yyval.val)=strdup(ss.str().c_str());
}
#line 2210 "parser.tab.c"
    break;

  case 84: /* IdentifierRest: COMMA Identifier IdentifierRest  */
#line 806 "parser.y"
{
   stringstream ss;
   ss << ", " << (yyvsp[-1].val) << (yyvsp[0].val);
   (yyval.val)=strdup(ss.str().c_str());
}
#line 2220 "parser.tab.c"
    break;

  case 85: /* IdentifierRest: %empty  */
#line 812 "parser.y"
   {
       (yyval.val)=strdup("");
   }
#line 2228 "parser.tab.c"
    break;


#line 2232 "parser.tab.c"

      default: break;
    }
  /* User semantic actions sometimes alter yychar, and that requires
     that yytoken be updated with the new translation.  We take the
     approach of translating immediately before every use of yytoken.
     One alternative is translating here after every semantic action,
     but that translation would be missed if the semantic action invokes
     YYABORT, YYACCEPT, or YYERROR immediately after altering yychar or
     if it invokes YYBACKUP.  In the case of YYABORT or YYACCEPT, an
     incorrect destructor might then be invoked immediately.  In the
     case of YYERROR or YYBACKUP, subsequent parser actions might lead
     to an incorrect destructor call or verbose syntax error message
     before the lookahead is translated.  */
  YY_SYMBOL_PRINT ("-> $$ =", YY_CAST (yysymbol_kind_t, yyr1[yyn]), &yyval, &yyloc);

  YYPOPSTACK (yylen);
  yylen = 0;

  *++yyvsp = yyval;

  /* Now 'shift' the result of the reduction.  Determine what state
     that goes to, based on the state we popped back to and the rule
     number reduced by.  */
  {
    const int yylhs = yyr1[yyn] - YYNTOKENS;
    const int yyi = yypgoto[yylhs] + *yyssp;
    yystate = (0 <= yyi && yyi <= YYLAST && yycheck[yyi] == *yyssp
               ? yytable[yyi]
               : yydefgoto[yylhs]);
  }

  goto yynewstate;


/*--------------------------------------.
| yyerrlab -- here on detecting error.  |
`--------------------------------------*/
yyerrlab:
  /* Make sure we have latest lookahead translation.  See comments at
     user semantic actions for why this is necessary.  */
  yytoken = yychar == YYEMPTY ? YYSYMBOL_YYEMPTY : YYTRANSLATE (yychar);
  /* If not already recovering from an error, report this error.  */
  if (!yyerrstatus)
    {
      ++yynerrs;
      yyerror (YY_("syntax error"));
    }

  if (yyerrstatus == 3)
    {
      /* If just tried and failed to reuse lookahead token after an
         error, discard it.  */

      if (yychar <= YYEOF)
        {
          /* Return failure if at end of input.  */
          if (yychar == YYEOF)
            YYABORT;
        }
      else
        {
          yydestruct ("Error: discarding",
                      yytoken, &yylval);
          yychar = YYEMPTY;
        }
    }

  /* Else will try to reuse lookahead token after shifting the error
     token.  */
  goto yyerrlab1;


/*---------------------------------------------------.
| yyerrorlab -- error raised explicitly by YYERROR.  |
`---------------------------------------------------*/
yyerrorlab:
  /* Pacify compilers when the user code never invokes YYERROR and the
     label yyerrorlab therefore never appears in user code.  */
  if (0)
    YYERROR;
  ++yynerrs;

  /* Do not reclaim the symbols of the rule whose action triggered
     this YYERROR.  */
  YYPOPSTACK (yylen);
  yylen = 0;
  YY_STACK_PRINT (yyss, yyssp);
  yystate = *yyssp;
  goto yyerrlab1;


/*-------------------------------------------------------------.
| yyerrlab1 -- common code for both syntax error and YYERROR.  |
`-------------------------------------------------------------*/
yyerrlab1:
  yyerrstatus = 3;      /* Each real token shifted decrements this.  */

  /* Pop stack until we find a state that shifts the error token.  */
  for (;;)
    {
      yyn = yypact[yystate];
      if (!yypact_value_is_default (yyn))
        {
          yyn += YYSYMBOL_YYerror;
          if (0 <= yyn && yyn <= YYLAST && yycheck[yyn] == YYSYMBOL_YYerror)
            {
              yyn = yytable[yyn];
              if (0 < yyn)
                break;
            }
        }

      /* Pop the current state because it cannot handle the error token.  */
      if (yyssp == yyss)
        YYABORT;


      yydestruct ("Error: popping",
                  YY_ACCESSING_SYMBOL (yystate), yyvsp);
      YYPOPSTACK (1);
      yystate = *yyssp;
      YY_STACK_PRINT (yyss, yyssp);
    }

  YY_IGNORE_MAYBE_UNINITIALIZED_BEGIN
  *++yyvsp = yylval;
  YY_IGNORE_MAYBE_UNINITIALIZED_END


  /* Shift the error token.  */
  YY_SYMBOL_PRINT ("Shifting", YY_ACCESSING_SYMBOL (yyn), yyvsp, yylsp);

  yystate = yyn;
  goto yynewstate;


/*-------------------------------------.
| yyacceptlab -- YYACCEPT comes here.  |
`-------------------------------------*/
yyacceptlab:
  yyresult = 0;
  goto yyreturnlab;


/*-----------------------------------.
| yyabortlab -- YYABORT comes here.  |
`-----------------------------------*/
yyabortlab:
  yyresult = 1;
  goto yyreturnlab;


/*-----------------------------------------------------------.
| yyexhaustedlab -- YYNOMEM (memory exhaustion) comes here.  |
`-----------------------------------------------------------*/
yyexhaustedlab:
  yyerror (YY_("memory exhausted"));
  yyresult = 2;
  goto yyreturnlab;


/*----------------------------------------------------------.
| yyreturnlab -- parsing is finished, clean up and return.  |
`----------------------------------------------------------*/
yyreturnlab:
  if (yychar != YYEMPTY)
    {
      /* Make sure we have latest lookahead translation.  See comments at
         user semantic actions for why this is necessary.  */
      yytoken = YYTRANSLATE (yychar);
      yydestruct ("Cleanup: discarding lookahead",
                  yytoken, &yylval);
    }
  /* Do not reclaim the symbols of the rule whose action triggered
     this YYABORT or YYACCEPT.  */
  YYPOPSTACK (yylen);
  YY_STACK_PRINT (yyss, yyssp);
  while (yyssp != yyss)
    {
      yydestruct ("Cleanup: popping",
                  YY_ACCESSING_SYMBOL (+*yyssp), yyvsp);
      YYPOPSTACK (1);
    }
#ifndef yyoverflow
  if (yyss != yyssa)
    YYSTACK_FREE (yyss);
#endif

  return yyresult;
}

#line 816 "parser.y"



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
   exit(1);
}





