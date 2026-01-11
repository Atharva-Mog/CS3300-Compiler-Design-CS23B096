package myvisitors;


import syntaxtree.*;
import visitor.GJDepthFirst;
import java.util.*;


public class typechecker extends GJDepthFirst<Object,Object> {

    public Map<String, ClassParameters> classes;
    String Currclass=null;
    String Currmethod=null;
    ClassParameters currentClass = null;
    MethodParameters currentMethod = null;
    public typechecker(Map<String, ClassParameters> classes)
    {
        this.classes=classes;
    }
         /**
    * f0 -> "class"
    * f1 -> Identifier()
    * f2 -> "{"
    * f3 -> "public"
    * f4 -> "static"
    * f5 -> "void"
    * f6 -> "main"
    * f7 -> "("
    * f8 -> "String"
    * f9 -> "["
    * f10 -> "]"
    * f11 -> Identifier()
    * f12 -> ")"
    * f13 -> "{"
    * f14 -> PrintStatement()
    * f15 -> "}"
    * f16 -> "}"
    */
    @Override
    public Object visit(MainClass n, Object argu) {
        Object _ret = null;
        n.f0.accept(this, argu);
        Currclass= n.f1.f0.toString();
        if(this.classes.get(Currclass)==null)
        {
            System.out.println("Error: Main class "+Currclass+" is not defined");
            System.exit(0);
        }
        n.f2.accept(this, argu);
        n.f3.accept(this, argu);
        n.f4.accept(this, argu);
        n.f5.accept(this, argu);
        n.f6.accept(this, argu);
        n.f7.accept(this,argu);
        n.f8.accept(this,argu);
        n.f9.accept(this,argu);
        n.f10.accept(this,argu);

        String paramName = n.f11.f0.toString();
        if (this.classes.get(Currclass).fields.get(paramName) == null) {
            System.out.println("Error: Parameter " + paramName + " is not defined in main method of class " + Currclass);
            System.exit(0);
        }
        n.f12.accept(this, argu);
        n.f13.accept(this, argu);
        n.f14.accept(this, argu);
        n.f15.accept(this, argu);
        n.f16.accept(this, argu);
        
        Currclass=null;
    
        return _ret;
    }

     /**
    * f0 -> "class"
    * f1 -> Identifier()
    * f2 -> "extends"
    * f3 -> Identifier()
    * f4 -> "{"
    * f5 -> ( VarDeclaration() )*
    * f6 -> ( MethodDeclaration() )*
    * f7 -> "}"
    */
    @Override
   public Object visit(ClassExtendsDeclaration n, Object argu) {
      Object _ret=null;
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      n.f2.accept(this, argu);
      n.f3.accept(this, argu);
      if(this.classes.get(n.f1.f0.toString())==null)
      {
          System.out.println("Error: Class "+n.f1.f0.toString()+" is not defined");
          System.exit(0);
      }
        Currclass=n.f1.f0.toString();
      n.f4.accept(this, argu);
      n.f5.accept(this, argu);
      n.f6.accept(this, argu);
      n.f7.accept(this, argu);

      Currclass=null;

      return _ret;
   }

      /**
    * f0 -> "public"
    * f1 -> Type()
    * f2 -> Identifier()
    * f3 -> "("
    * f4 -> ( FormalParameterList() )?
    * f5 -> ")"
    * f6 -> "{"
    * f7 -> ( VarDeclaration() )*
    * f8 -> ( Statement() )*
    * f9 -> "return"
    * f10 -> Expression()
    * f11 -> ";"
    * f12 -> "}"
    */
    //ask madhav how to check type of expression if it is correct or not 
    @Override
   public Object visit(MethodDeclaration n, Object argu) {
    Object _ret=null;
    n.f0.accept(this, argu);
    String fun_ret_type=n.f1.f0.toString();
    n.f2.accept(this, argu);
    Currmethod=n.f2.f0.toString();
    if(this.classes.get(Currclass).methods.get(Currmethod)==null)
    {
        System.out.println("Error: Method " + Currmethod + "does not exist in the Currentclass "+ Currclass);
    }
    n.f3.accept(this, argu);
    if(this.classes.get(n.f2.f0.toString())==null)
    {
        System.out.println("Error: Method "+n.f2.f0.toString()+" is not defined");
        System.exit(0);
    }
    n.f4.accept(this, argu);
    n.f5.accept(this, argu);
    n.f6.accept(this, argu);
    n.f7.accept(this, argu);
    n.f8.accept(this, argu);
    n.f9.accept(this, argu);
    String ret_type=n.f10.f0.toString();
    if(ret_type!=fun_ret_type)
    {
        System.out.println("The return type of the function does not match the expression in the return \n");
    }
    n.f11.accept(this, argu);
    n.f12.accept(this, argu);
    return _ret;
 }

    /**
    * f0 -> "int"
    * f1 -> "["
    * f2 -> "]"
    */
    @Override
    public Object visit(ArrayType n, Object argu) {
        n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        n.f2.accept(this, argu);
        Object _ret="int[]";
        return _ret;
     }

       /**
    * f0 -> "boolean"
    */
    @Override
   public Object visit(BooleanType n, Object argu) {
   // R _ret=null;
    n.f0.accept(this, argu);
    Object _ret="boolean";
    return _ret;
 }

 /**
  * f0 -> "int"
  */
  @Override
 public Object visit(IntegerType n, Object argu) {
    //R _ret=null;
    n.f0.accept(this, argu);
    Object _ret="int";
    return _ret;
 }

  /**
    * f0 -> Identifier()
    * f1 -> "="
    * f2 -> Expression()
    * f3 -> ";"
    */
    @Override
    public Object visit(AssignmentStatement n, Object argu) {
        Object _ret=null;
        String idnt=n.f0.f0.toString();
        String typeidnt=null;
        if(Currclass!=null)
        {
            if(Currmethod!=null)
            {
            if(this.classes.get(Currclass).methods.get(Currmethod).localVars.get(idnt)==null)
            {
               System.out.println("This variable "+ idnt+ "was not defined in this method of this class. \n");
            }
            else
            {
                typeidnt=this.classes.get(Currclass).methods.get(Currmethod).localVars.get(idnt);
            }
            }
            else
            {
                if(this.classes.get(Currclass).fields.get(idnt)==null)
                {
                   System.out.println("This variable "+ idnt+ "was not defined in class. \n");
                }
                else
                {
                    typeidnt=this.classes.get(Currclass).methods.get(Currmethod).localVars.get(idnt);
                }
            }
        }
        n.f1.accept(this, argu);
        
        String typeexpr=n.f2.accept(this, argu);
        if(typeexpr==typeidnt)
        {

        }
        else if(classes.get(typeexpr).parentClassName=typeidnt)
        {

        }
        else
        {
            System.out.println("Invalid LHS and RHS.\n");
        }
        n.f3.accept(this, argu);
        return _ret;
     }

     /**
    * f0 -> Identifier()
    * f1 -> "["
    * f2 -> Expression()
    * f3 -> "]"
    * f4 -> "="
    * f5 -> Expression()
    * f6 -> ";"
    */
    @Override
   public Object visit(ArrayAssignmentStatement n, Object argu) {
    Object _ret=null;
    String idnt=n.f0.f0.toString();
    String typeidnt=null;
    if(Currclass!=null)
    {
        if(Currmethod!=null)
        {
        if(this.classes.get(Currclass).methods.get(Currmethod).localVars.get(idnt)==null)
        {
           System.out.println("This variable "+ idnt+ "was not defined in this method of this class. \n");
        }
        else
        {
            typeidnt=this.classes.get(Currclass).methods.get(Currmethod).localVars.get(idnt);
        }
        }
        else
        {
            if(this.classes.get(Currclass).fields.get(idnt)==null)
            {
               System.out.println("This variable "+ idnt+ "was not defined in class. \n");
            }
            else
            {
                typeidnt=this.classes.get(Currclass).methods.get(Currmethod).localVars.get(idnt);
            }
        }
    }
    n.f1.accept(this, argu);
    String typen=n.f2.accept(this, argu);
    if(typen!="int")
    {
        System.out.println("Integer is required inside the square braces, not anything else.\n");
    }
    n.f3.accept(this, argu);
    n.f4.accept(this, argu);
    String typeexpr=n.f5.accept(this, argu);
    if(typeidnt!=typeexpr)
    {
        System.out.println("Array must only contain integers, bakchodi detected.\n");
    }
    n.f6.accept(this, argu);
    return _ret;
 }

 /**
    * f0 -> "if"
    * f1 -> "("
    * f2 -> Expression()
    * f3 -> ")"
    * f4 -> Statement()
    */
    @Override
    public Object visit(IfthenStatement n, Object argu) {
        Object _ret=null;
        n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        String typeexpr=n.f2.accept(this, argu);
        if(typeexpr!="boolean")
        {
            System.out.println("The expression inside an if condition must be a boolean and nothing else.\n");
        }
        n.f3.accept(this, argu);
        n.f4.accept(this, argu);
        return _ret;
     }

      /**
    * f0 -> "if"
    * f1 -> "("
    * f2 -> Expression()
    * f3 -> ")"
    * f4 -> Statement()
    * f5 -> "else"
    * f6 -> Statement()
    */
    @Override
   public Object visit(IfthenElseStatement n, Object argu) {
    Object _ret=null;
    n.f0.accept(this, argu);
    n.f1.accept(this, argu);
    String typeexpr=n.f2.accept(this, argu);
    if(typeexpr!="boolean")
        {
            System.out.println("The expression inside an if condition must be a boolean and nothing else.\n");
        }
    n.f3.accept(this, argu);
    n.f4.accept(this, argu);
    n.f5.accept(this, argu);
    n.f6.accept(this, argu);
    return _ret;
 }

  /**
    * f0 -> "while"
    * f1 -> "("
    * f2 -> Expression()
    * f3 -> ")"
    * f4 -> Statement()
    */
    @Override
    public Object visit(WhileStatement n, Object argu) {
        Object _ret=null;
        n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        String typeexpr=n.f2.accept(this, argu);
        if(typeexpr!="boolean")
        {
            System.out.println("The expression inside an if condition must be a boolean and nothing else.\n");
        }
        n.f3.accept(this, argu);
        n.f4.accept(this, argu);
        return _ret;
     }

      /**
    * f0 -> "System.out.println"
    * f1 -> "("
    * f2 -> Expression()
    * f3 -> ")"
    * f4 -> ";"
    */
    @Override
   public Object visit(PrintStatement n, Object argu) {
    Object _ret=null;
    n.f0.accept(this, argu);
    n.f1.accept(this, argu);
    String typeexpr=n.f2.accept(this, argu);
    if(typeexpr!="int")
    {
        System.out.println("Print statement can only take integer values, nothing else.\n");
    }
    n.f3.accept(this, argu);
    n.f4.accept(this, argu);
    return _ret;
 }

 /**
    * f0 -> PrimaryExpression()
    * f1 -> "&&"
    * f2 -> PrimaryExpression()
    */
    @Override
    public Object visit(AndExpression n, Object argu) {
        Object _ret=null;
        String type1=n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        String type2=n.f2.accept(this, argu);
        if(type1!="boolean" || type2!="boolean")
        {
            System.out.println("When you are performing a logical AND, both primaryexps must be booleans and nothing else.\n");
        }
        return _ret;
     }

      /**
    * f0 -> PrimaryExpression()
    * f1 -> "||"
    * f2 -> PrimaryExpression()
    */
    @Override
   public Object visit(OrExpression n, Object argu) {
    Object _ret=null;
    String type1=n.f0.accept(this, argu);

    n.f1.accept(this, argu);
    String type2=n.f2.accept(this, argu);
    if(type1!="boolean" || type2!="boolean")
    {
        System.out.println("While doing a logical OR, both the types must be boolean, do not do bakchodi\n.");
    }

    return _ret;
 }
  

   /**
    * f0 -> PrimaryExpression()
    * f1 -> "<="
    * f2 -> PrimaryExpression()
    */
    @Override
    public Object visit(CompareExpression n, Object argu) {
        Object _ret=null;
        String type1=n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        String type2=n.f2.accept(this, argu);
        if(type1!="int" || type2!="int")
        {
            System.out.println("On doing comparison, both must be integers.\n");
        }
        return _ret;
     }

     /**
    * f0 -> PrimaryExpression()
    * f1 -> "!="
    * f2 -> PrimaryExpression()
    */
    @Override
   public Object visit(neqExpression n, Object argu) {
    Object _ret=null;
    String type1=n.f0.accept(this, argu);
    n.f1.accept(this, argu);
    String type2=n.f2.accept(this, argu);
    if(type1!=type2)
    {
        System.out.println("You cannot check the equivalence of two non matching identifiers with different types itself.\n");
    }
    return _ret;
 }

  /**
    * f0 -> PrimaryExpression()
    * f1 -> "+"
    * f2 -> PrimaryExpression()
    */
    @Override
    public Object visit(AddExpression n, Object argu) {
        Object _ret=null;
        String type1=n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        String type2=n.f2.accept(this, argu);
        if(type1!="int" || type2!="int")
        {
            System.out.println("On perfroming addition, both expressions must be integers and nothing else.\n");
        }
        return _ret;
     }

     /**
    * f0 -> PrimaryExpression()
    * f1 -> "-"
    * f2 -> PrimaryExpression()
    */
    @Override
   public Object visit(MinusExpression n, Object argu) {
    Object _ret=null;
   String type1=n.f0.accept(this, argu);
    n.f1.accept(this, argu);
    String type2=n.f2.accept(this, argu);
    if(type1!="int" || type2!="int")
    {
        System.out.println("SUbtraction requires two integers.\n");
    }
    return _ret;
 }

 /**
    * f0 -> PrimaryExpression()
    * f1 -> "*"
    * f2 -> PrimaryExpression()
    */
    @Override
    public Object visit(TimesExpression n, Object argu) {
        Object _ret=null;
        String type1=n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        String type2=n.f2.accept(this, argu);
        if(type1!="int" || type2!="int")
        {
            System.out.println("Multiplication can only happen between integers.\n");
        }
        return _ret;
     }
  
     /**
      * f0 -> PrimaryExpression()
      * f1 -> "/"
      * f2 -> PrimaryExpression()
      */
      @Override
     public Object visit(DivExpression n, Object argu) {
        Object _ret=null;
        String type1=n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        String type2=n.f2.accept(this, argu);
        if(type1!="int" || type2!="int")
        {
            System.out.println("Division can only happen between integers.\n");
        }
        return _ret;
     }


      /**
    * f0 -> PrimaryExpression()
    * f1 -> "["
    * f2 -> PrimaryExpression()
    * f3 -> "]"
    */
    @Override
   public Object visit(ArrayLookup n, Object argu) {
    Object _ret=null;
    String idnt=n.f0.f0.toString();
    if(Currclass!=null)
    {
        if(currentMethod!=null)
        {
            if(this.classes.get(Currclass).methods.get(Currmethod).localVars.get(idnt)==null && this.classes.get(Currclass).fields.get(idnt)==null)
            {
                System.out.println("Variable not even declared in this current class or method.\n");
            }
            else
            {
                String typeiden=null;
                if(this.classes.get(Currclass).methods.get(Currmethod).localVars.get(idnt)!=null)
                {
                    typeiden=this.classes.get(Currclass).methods.get(Currmethod).localVars.get(idnt);
                }
                else if(this.classes.get(Currclass).fields.get(idnt)!=null)
                {
                    typeiden=this.classes.get(Currclass).fields.get(idnt);
                }
                if(typeiden!="int[]")
                {
                    System.out.println("the field is not even an array hence cannot access.\n");
                }
            }

        }
    }
    n.f1.accept(this, argu);
    n.f2.accept(this, argu);
    String typeinside=n.f3.accept(this, argu);
    if(typeinside!="int")
    {
        System.out.println("You can only have an integer inside to access an array.\n");
    }
    return _ret;
 }


 /**
    * f0 -> PrimaryExpression()
    * f1 -> "."
    * f2 -> "length"
    */
    @Override
    public Object visit(ArrayLength n, Object argu) {
        Object _ret=null;
        String idnt=n.f0.f0.toString();
        
        if(Currclass!=null)
        {
            if(currentMethod!=null)
            {
                if(this.classes.get(Currclass).methods.get(Currmethod).localVars.get(idnt)==null && this.classes.get(Currclass).fields.get(idnt)==null)
                {
                    System.out.println("Variable not even declared in this current class or method.\n");
                }
                else
                {
                    String typeiden=null;
                    if(this.classes.get(Currclass).methods.get(Currmethod).localVars.get(idnt)!=null)
                    {
                        typeiden=this.classes.get(Currclass).methods.get(Currmethod).localVars.get(idnt);
                    }
                    else if(this.classes.get(Currclass).fields.get(idnt)!=null)
                    {
                        typeiden=this.classes.get(Currclass).fields.get(idnt);
                    }
                    if(typeiden!="int[]")
                    {
                        System.out.println("the field is not even an array and hence length is not even defined.\n");
                    }
                }
    
            }
        }

        n.f1.accept(this, argu);
        n.f2.accept(this, argu);
        return _ret;
     }

     /**
    * f0 -> <INTEGER_LITERAL>
    */
    @Override
   public Object visit(IntegerLiteral n, Object argu) {
    Object _ret="int";
    n.f0.accept(this, argu);
    return _ret;
 }

 /**
    * f0 -> "true"
    */
    @Override
    public Object visit(TrueLiteral n, Object argu) {
        Object _ret="boolean";
        n.f0.accept(this, argu);
        return _ret;
     }


/**
    * f0 -> "false"
    */
    public Object visit(FalseLiteral n, Object argu) {
        Object _ret="boolean";
        n.f0.accept(this, argu);
        return _ret;
     }


      /**
    * f0 -> <IDENTIFIER>
    */
    @Override
   public Object visit(Identifier n, Object argu) {
   String id=n.f0.toString();
   Object typ=null;
    if(Currclass!=null)
    {
        if(Currmethod!=null)
        {
            typ=this.classes.get(Currclass).methods.get(Currmethod).localVars.get(id);
        }
        if(typ==null)
        {
            typ=this.classes.get(Currclass).fields.get(id);
        }
    }
    if(typ==null)
    {
        System.out.println("The variable is not declared in the class or method.\n");
    }
    return typ;
 }



   /**
    * f0 -> "new"
    * f1 -> "int"
    * f2 -> "["
    * f3 -> Expression()
    * f4 -> "]"
    */
    @Override
    public Object visit(ArrayAllocationExpression n, Object argu) {
        Object _ret=null;
        n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        n.f2.accept(this, argu);
        String typeexpr=n.f3.accept(this, argu);
        if(typeexpr!="int")
        {
            System.out.println("New array allocation is happening but the expression inside the square braces is not an integer.\n");
        }
        n.f4.accept(this, argu);
        _ret="int[]";
        return _ret;
     }
     
    
}
