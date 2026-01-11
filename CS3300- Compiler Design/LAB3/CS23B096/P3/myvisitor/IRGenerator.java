package myvisitor;

import syntaxtree.*;
import visitor.GJDepthFirst;
import java.util.*;

public class IRGenerator extends GJDepthFirst<Object, Object> {

   public Map<String, ClassParameters> classes;
   public Map<String, String> tempreg = new HashMap<>(); // for local variables
   public int tempCounter = 500; // starting from 500, as we need to store vtables and other arguments to be in
                                 // the initial temps
   public int labelCounter = 0;
   String currclass = null;
   String currmethod = null;
   public int numberofargs = 1;
   int remaining = 0;
   boolean printflag = false;

   public StringBuilder ir = new StringBuilder();

   public IRGenerator(Map<String, ClassParameters> symboltable) {
      this.classes = symboltable;
   }

   private String newtempcounter() {   //newtempcounter writes the string TEMP also
      return " TEMP " + (tempCounter++);
   }

   private String newargcounter() {    //newarg counter writes the string TEMP also
      return " TEMP " + (numberofargs++);
   }

   public String getIR() {
      return ir.toString();
   }

   public String isclassfield(String varname) {
      for (Map.Entry<String, ClassParameters> entry : classes.entrySet()) {
         String className = entry.getKey();
         ClassParameters cp = entry.getValue();
         if (cp.fields.containsKey(varname)) {
            return className; // found varname as a field in this class
         }
      }
      return null; // not found in any class
   }

   public String ismethodfield(String varname) {
      // iterate over all classes
      for (Map.Entry<String, ClassParameters> classEntry : classes.entrySet()) {
         String className = classEntry.getKey();
         ClassParameters cp = classEntry.getValue();

         // iterate over all methods of this class
         for (Map.Entry<String, MethodParameters> methodEntry : cp.methods.entrySet()) {
            String methodName = methodEntry.getKey();
            MethodParameters mp = methodEntry.getValue();

            // check parameters
            if (mp.parameters.containsKey(varname)) {
               return className + "," + methodName;
            }
            // check locals
            if (mp.fields.containsKey(varname)) {
               return className + "," + methodName;
            }
         }
      }

      return null; // not found
   }

   String getretType(String s) {
      if (currclass == null || currmethod == null)
         return "";
      ClassParameters cur = classes.get(currclass);
      MethodParameters mtd = classes.get(currclass).finalmethods.get(currmethod);

      if (mtd.fields.get(s) != null) {
         return mtd.fields.get(s);
      } else if (mtd.parameters.get(s) != null) {
         return mtd.parameters.get(s);
      } else if (cur.finalfields.get(s) != null) {
         return cur.finalfields.get(s).type;
      }

      return "";
   }

   public int getoffset(String currclass, String vname) {
      ClassParameters cp = classes.get(currclass);
      if (cp == null || cp.finalfields == null) return -1;
  
      List<Map.Entry<String, Fieldinfo>> entries =
          new ArrayList<>(cp.finalfields.entrySet());
  
      for (int i = entries.size() - 1; i >= 0; i--) {
          Map.Entry<String, Fieldinfo> entry = entries.get(i);
          String fname = entry.getKey();
          Fieldinfo fi = entry.getValue();
          if (fname.equals(vname)) {
              return i;
          }
      }
      return -1;
  }
  

   public Object visit(NodeList n, Object argu) {
      Object _ret = null;
      int _count = 0;
      for (Enumeration<Node> e = n.elements(); e.hasMoreElements();) {
         e.nextElement().accept(this, argu);
         _count++;
      }
      return _ret;
   }

   public Object visit(NodeListOptional n, Object argu) {
      if (n.present()) {
         Object _ret = null;
         int _count = 0;
         for (Enumeration<Node> e = n.elements(); e.hasMoreElements();) {
            e.nextElement().accept(this, argu);
            _count++;
         }
         return _ret;
      } else
         return null;
   }

   public Object visit(NodeOptional n, Object argu) {
      if (n.present())
         return n.node.accept(this, argu);
      else
         return null;
   }

   public Object visit(NodeSequence n, Object argu) {
      Object _ret = null;
      int _count = 0;
      for (Enumeration<Node> e = n.elements(); e.hasMoreElements();) {
         e.nextElement().accept(this, argu);
         _count++;
      }
      return _ret;
   }

   public Object visit(NodeToken n, Object argu) {
      return null;
   }

   /**
    * f0 -> ( ImportFunction() )?
    * f1 -> MainClass()
    * f2 -> ( TypeDeclaration() )*
    * f3 -> <EOF>
    */
   @Override
   public Object visit(Goal n, Object argu) {
      Object _ret = null;
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      n.f2.accept(this, argu);
      n.f3.accept(this, argu);
      return _ret;
   }

   /**
    * f0 -> "import"
    * f1 -> "java.util.function.Function"
    * f2 -> ";"
    */
   @Override
   public Object visit(ImportFunction n, Object argu) {
      Object _ret = null;
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      n.f2.accept(this, argu);
      return _ret;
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

      ir.append(" MAIN \n");
      printflag = true;
      n.f0.accept(this, argu);

      n.f1.accept(this, argu);
      currclass = (String) n.f1.f0.toString();

      n.f2.accept(this, argu);
      n.f3.accept(this, argu);
      n.f4.accept(this, argu);
      n.f5.accept(this, argu);

      n.f6.accept(this, argu);
      n.f7.accept(this, argu);
      n.f8.accept(this, argu);
      n.f9.accept(this, argu);
      n.f10.accept(this, argu);
      n.f11.accept(this, argu);
      n.f12.accept(this, argu);
      n.f13.accept(this, argu);

      currmethod = "main";
      printflag = false;
      n.f14.accept(this, argu);

      ir.append(" END \n");
      n.f15.accept(this, argu);
      n.f16.accept(this, argu);
      currmethod = null;
      currclass = null;
      return _ret;
   }

   /**
    * f0 -> ClassDeclaration()
    * | ClassExtendsDeclaration()
    */
   public Object visit(TypeDeclaration n, Object argu) {
      Object _ret = null;
      n.f0.accept(this, argu);
      return _ret;
   }

   /**
    * f0 -> "class"
    * f1 -> Identifier()
    * f2 -> "{"
    * f3 -> ( VarDeclaration() )*
    * f4 -> ( MethodDeclaration() )*
    * f5 -> "}"
    */
   @Override
   public Object visit(ClassDeclaration n, Object argu) {
      Object _ret = null;
      n.f0.accept(this, argu);
      currclass = n.f1.f0.toString();
      printflag = true;
      n.f1.accept(this, argu);
      n.f2.accept(this, argu);
      //n.f3.accept(this, argu);
      printflag = false;
      n.f4.accept(this, argu);
      n.f5.accept(this, argu);
      currclass = null;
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
      Object _ret = null;
      currclass = n.f1.f0.toString();
      printflag = true;
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      n.f2.accept(this, argu);
      n.f3.accept(this, argu);
      n.f4.accept(this, argu);
      //n.f5.accept(this, argu);
      printflag = false;
      n.f6.accept(this, argu);
      n.f7.accept(this, argu);
      currclass = null;
      return _ret;
   }

   /**
    * f0 -> Type()
    * f1 -> Identifier()
    * f2 -> ";"
    */
   public Object visit(VarDeclaration n, Object argu) {
      Object _ret = null;
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      String varname = n.f1.f0.toString();

      tempreg.put(varname, newtempcounter());

      n.f2.accept(this, argu);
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
   @Override
   public Object visit(MethodDeclaration n, Object argu) {
      Object _ret = null;
      tempreg = new HashMap<>();
      printflag = true;
      numberofargs = 1;
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      n.f2.accept(this, argu);

      n.f3.accept(this, argu);

      // parameter_number_incrementer=1;
      n.f4.accept(this, argu);
      ir.append(currclass + "_" + n.f2.f0.toString() + " [ " + numberofargs + "]" + "\n");
      ir.append(" BEGIN\n");
      n.f5.accept(this, argu);
      n.f6.accept(this, argu);
      n.f7.accept(this, argu);
      printflag = false;
      currmethod = n.f2.f0.toString();
      n.f8.accept(this, argu);
      n.f9.accept(this, argu);
      ir.append(" RETURN \n");
      n.f10.accept(this, argu);
      currmethod = null;
      ir.append(" END\n");
      n.f11.accept(this, argu);
      n.f12.accept(this, argu);

      currmethod = null;
      tempreg = null;
      numberofargs = 1;
      // parameter_number_incrementer=1;

      return _ret;
   }

   /**
    * done
    * f0 -> FormalParameter()
    * f1 -> ( FormalParameterRest() )*
    */
   public Object visit(FormalParameterList n, Object argu) {
      Object _ret = null;
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      return _ret;
   }

   /**
    * f0 -> Type()
    * f1 -> Identifier()
    */
   public Object visit(FormalParameter n, Object argu) {
      Object _ret = null;
      // numberofargs++;
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      String param1 = n.f1.f0.toString();
      tempreg.put(param1, newargcounter());
      return _ret;
   }

   /**
    * f0 -> ","
    * f1 -> FormalParameter()
    */
   public Object visit(FormalParameterRest n, Object argu) {
      Object _ret = null;
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      // numberofargs++;
      return _ret;
   }

   /**
    * f0 -> ArrayType()
    * | BooleanType()
    * | IntegerType()
    * | Identifier()
    * | LambdaType()
    */
   @Override
   public Object visit(Type n, Object argu) {
      Object _ret = null;
      n.f0.accept(this, argu);
      return _ret;
   }

   /**
    * f0 -> "int"
    * f1 -> "["
    * f2 -> "]"
    */
   public Object visit(ArrayType n, Object argu) {
      // Object _ret=null;
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      n.f2.accept(this, argu);

      return "int[]";
   }

   /**
    * f0 -> "boolean"
    */
   @Override
   public Object visit(BooleanType n, Object argu) {
      // Object _ret=null;
      n.f0.accept(this, argu);
      return "boolean";
   }

   /**
    * f0 -> "int"
    */
   @Override
   public Object visit(IntegerType n, Object argu) {
      // Object _ret=null;
      n.f0.accept(this, argu);
      return "int";
   }

   /*
    * f0 -> "Function"
    * f1 -> "<"
    * f2 -> Identifier()
    * f3 -> ","
    * f4 -> Identifier()
    * f5 -> ">"
    */
   @Override
   public Object visit(LambdaType n, Object argu) {
      // Object _ret=null;
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      n.f2.accept(this, argu);
      n.f3.accept(this, argu);
      n.f4.accept(this, argu);
      n.f5.accept(this, argu);
      return n.f2.f0.toString() + "#" + n.f4.f0.toString();

   }

   /**
    * f0 -> Block()
    * | AssignmentStatement()
    * | ArrayAssignmentStatement()
    * | IfStatement()
    * | WhileStatement()
    * | PrintStatement()
    */
   @Override
   public Object visit(Statement n, Object argu) {
      Object _ret = null;
      n.f0.accept(this, argu);
      return _ret;
   }

   /**
    * f0 -> "{"
    * f1 -> ( Statement() )*
    * f2 -> "}"
    */
   @Override
   public Object visit(Block n, Object argu) {
      Object _ret = null;
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      n.f2.accept(this, argu);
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
      Object _ret = null;
      // n.f0.accept(this, argu);

      String varname = n.f0.f0.toString();
      if (tempreg != null && tempreg.containsKey(varname)) {
         String temp = tempreg.get(varname);
         ir.append(" MOVE " + temp + "\n");
         // n.f0.accept(this, argu);
      } else {
         ir.append(" HSTORE TEMP 0 " + 4 * (1 + getoffset(currclass,varname)) + "\n");
      }
      // printflag=false;
      // remaining=1;
      // ir.append("hiiii"+n.f0.toString());

      // remaining=0;
      n.f1.accept(this, argu);
      n.f2.accept(this, argu);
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
      Object _ret = null;
      String idennm = n.f0.f0.toString();
      String nm = newtempcounter();
      if (tempreg != null && tempreg.containsKey(idennm)) {
         String f=tempreg.get(idennm);
         ir.append(" MOVE " + nm + " "+f+"\n");
      } else {
         ir.append(
               " HLOAD " + nm + " TEMP 0 " + 4 * (1 + getoffset(currclass,idennm)) + "\n");
      }
      //remaining = 1;
      //n.f0.accept(this, argu);
      //remaining = 0;

      // n.f0.accept(this, argu);
      n.f1.accept(this, argu);

      String ofset = newtempcounter();
      String siz = newtempcounter();

      ir.append(" HLOAD " + siz + " " + nm + " 0\n");
      ir.append(" MOVE " + ofset + "\n");

      n.f2.accept(this, argu);
      int l1 = labelCounter++;

      ir.append(" CJUMP  NE TIMES  LE " + " 0 " + ofset + " LE  TIMES 4 PLUS 1 " + ofset + " " + siz + " 1 " + " L" + l1
            + "\n");
      ir.append(" ERROR \n");

      ir.append("L" + l1 + "\n");
      ir.append(" NOOP\n");

      String tomov = newtempcounter();

      ir.append(" MOVE " + tomov + " PLUS PLUS 4 TIMES 4 " + ofset + " " + nm + "\n");

      String strval = newtempcounter();

  
      n.f3.accept(this, argu);
      n.f4.accept(this, argu);
      ir.append(" MOVE " + strval + "\n");
      n.f5.accept(this, argu);
      ir.append(" HSTORE " + tomov + " 0 " + strval + "\n");
      n.f6.accept(this, argu);
      return _ret;
   }

   /**
    * f0 -> IfthenElseStatement()
    * | IfthenStatement()
    */
   @Override
   public Object visit(IfStatement n, Object argu) {
      Object _ret = null;
      n.f0.accept(this, argu);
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

      int l1 = labelCounter++;

      n.f0.accept(this, argu);
      n.f1.accept(this, argu);

      ir.append(" CJUMP " + "\n");
      n.f2.accept(this, argu);

      ir.append(" L" + l1 + "\n");

      n.f3.accept(this, argu);
      n.f4.accept(this, argu);

      ir.append(" L" + l1 + "\n");
      ir.append(" NOOP \n"); // A 'No Operation' is good practice at a label.

      return null;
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

      // Object _ret=null;
      int l1 = labelCounter++;
      int l2 = labelCounter++;

      n.f0.accept(this, argu);
      n.f1.accept(this, argu);

      ir.append(" CJUMP " + "\n");
      n.f1.accept(this, argu);

      n.f2.accept(this, argu);
      ir.append("L" + l1 + "\n");
      n.f3.accept(this, argu);

      n.f4.accept(this, argu);
      ir.append(" JUMP " + "L" + l2 + "\n");
      n.f5.accept(this, argu);
      ir.append(" L" + l1 + "\n");
      ir.append(" NOOP\n");
      n.f6.accept(this, argu);
      ir.append(" L" + l2 + "\n");
      ir.append(" NOOP\n");

      return null;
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
      Object _ret = null;
      int startlabel = labelCounter++;
      int endlabel = labelCounter++;

      ir.append(" L" + startlabel + "\n");
      ir.append(" NOOP \n");
      n.f0.accept(this, argu);

      // String condtemp = (String) n.f2.accept(this, argu);
      ir.append(" CJUMP \n");
      n.f1.accept(this, argu);
      n.f2.accept(this, argu);
      ir.append(" L" + endlabel + "\n");
      n.f3.accept(this, argu);
      n.f4.accept(this, argu);
      ir.append(" JUMP L" + startlabel + "\n");

      ir.append(" L" + endlabel + "\n");
      ir.append(" NOOP\n");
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
      Object _ret = null;

      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      ir.append(" PRINT  \n");
      n.f2.accept(this, argu);
      n.f3.accept(this, argu);
      n.f4.accept(this, argu);
      return _ret;
   }

   /**
    * f0 -> OrExpression()
    * | AndExpression()
    * | CompareExpression()
    * | neqExpression()
    * | AddExpression()
    * | MinusExpression()
    * | TimesExpression()
    * | DivExpression()
    * | ArrayLookup()
    * | ArrayLength()
    * | MessageSend()
    * | LambdaExpression()
    * | PrimaryExpression()
    */
   @Override
   public Object visit(Expression n, Object argu) {
      Object _ret = null;
      _ret = n.f0.accept(this, argu);
      return _ret;
   }

   /**
    * //not yet done
    * f0 -> "("
    * f1 -> Identifier()
    * f2 -> ")"
    * f3 -> "->"
    * f4 -> Expression()
    */
   @Override
   public Object visit(LambdaExpression n, Object argu) {
      Object _ret = null;
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      n.f2.accept(this, argu);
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

      ir.append(" NE TIMES \n");
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      n.f2.accept(this, argu);
      ir.append("0 \n");
      return "boolean";
   }

   /**
    * f0 -> PrimaryExpression()
    * f1 -> "||"
    * f2 -> PrimaryExpression()
    */
   @Override
   public Object visit(OrExpression n, Object argu) {
      Object _ret = null;
      ir.append(" NE PLUS \n");
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      n.f2.accept(this, argu);
      ir.append(" 0 \n");
      return "boolean";
   }

   /**
    * f0 -> PrimaryExpression()
    * f1 -> "<="
    * f2 -> PrimaryExpression()
    */
   @Override
   public Object visit(CompareExpression n, Object argu) {
      Object _ret = null;
      ir.append(" LE \n");
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      n.f2.accept(this, argu);
      return "boolean";
   }

   /**
    * f0 -> PrimaryExpression()
    * f1 -> "!="
    * f2 -> PrimaryExpression()
    */
   @Override
   public Object visit(neqExpression n, Object argu) {
      Object _ret = null;
      ir.append("NE \n");
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      n.f2.accept(this, argu);
      return "boolean";
   }

   /**
    * f0 -> PrimaryExpression()
    * f1 -> "+"
    * f2 -> PrimaryExpression()
    */
   @Override
   public Object visit(AddExpression n, Object argu) {
      Object _ret = null;
      ir.append(" PLUS \n");
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      n.f2.accept(this, argu);
      return "int";
   }

   /**
    * f0 -> PrimaryExpression()
    * f1 -> "-"
    * f2 -> PrimaryExpression()
    */
   @Override
   public Object visit(MinusExpression n, Object argu) {
      Object _ret = null;
      ir.append(" MINUS \n");
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      n.f2.accept(this, argu);
      return "int";
   }

   /**
    * f0 -> PrimaryExpression()
    * f1 -> "*"
    * f2 -> PrimaryExpression()
    */
   @Override
   public Object visit(TimesExpression n, Object argu) {
      Object _ret = null;
      ir.append(" TIMES \n");
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      n.f2.accept(this, argu);
      return "int";
   }

   /**
    * f0 -> PrimaryExpression()
    * f1 -> "/"
    * f2 -> PrimaryExpression()
    */
   @Override
   public Object visit(DivExpression n, Object argu) {
      Object _ret = null;
      ir.append(" DIV \n");
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      n.f2.accept(this, argu);
      return _ret;
   }

   /**
    * 
    * f0 -> PrimaryExpression()
    * f1 -> "["
    * f2 -> PrimaryExpression()
    * f3 -> "]"
    */
   @Override
   public Object visit(ArrayLookup n, Object argu) {
      Object _ret = null;
      String addr = newtempcounter();
      String of = newtempcounter();
      ir.append(" BEGIN \n");
      ir.append(" MOVE " + addr + "\n");

      n.f0.accept(this, argu);
      n.f1.accept(this, argu);

      ir.append(" MOVE " + of + "\n");

      n.f2.accept(this, argu);
      n.f3.accept(this, argu);

      String ans = newtempcounter();
      String t = newtempcounter();
      String sz = newtempcounter();

      int l1 = labelCounter++;

      ir.append(" HLOAD " + sz + " " + addr + " 0 \n");

      ir.append(
            " CJUMP  NE TIMES  LE " + " 0 " + of + " LE  TIMES 4 PLUS 1 " + of + " " + sz + " 1 " + " L" + l1 + "\n");
      ir.append(" ERROR\n");

      ir.append("L" + l1 + "\n");
      ir.append(" NOOP\n");

      ir.append(" MOVE " + t + " PLUS 4 PLUS " + addr + " TIMES 4 " + of + "\n");

      ir.append(" HLOAD " + ans + " " + t + " 0 " + "\n");
      ir.append(" RETURN \n");
      ir.append(ans + "\n");
      ir.append(" END\n");

      return _ret;
   }

   /**
    * //left to be done
    * f0 -> PrimaryExpression()
    * f1 -> "."
    * f2 -> "length"
    */
   @Override
   public Object visit(ArrayLength n, Object argu) {

      String tot = newtempcounter();
      String paddr = newtempcounter();
      ir.append(" BEGIN \n");
      ir.append(" MOVE " + paddr + "\n");
      n.f0.accept(this, argu);

      n.f1.accept(this, argu);
      n.f2.accept(this, argu);

      ir.append(" HLOAD " + tot + " " + paddr + " " + " 0 " + "\n");
      ir.append(" MOVE " + tot + "MINUS DIV " + tot + " 4 1 \n");
      ir.append(" RETURN \n");
      ir.append(tot + "\n");
      ir.append(" END \n");
      return null;
   }

   /**
    * left to be done
    * f0 -> PrimaryExpression()
    * f1 -> "."
    * f2 -> Identifier()
    * f3 -> "("
    * f4 -> ( ExpressionList() )?
    * f5 -> ")"
    */
   @Override
   public Object visit(MessageSend n, Object argu) {
      Object _ret = null;

      String paddr = newtempcounter();
      String vt = newtempcounter();
      String fun = newtempcounter();
      ir.append(" BEGIN \n");
      ir.append(" MOVE " + paddr + "\n");

      String pmname = (String) n.f0.accept(this, argu);
      String mtdname = n.f2.f0.toString();
      // System.out.println(pmname + " 67 "+ mtdname);

      // n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      printflag = true;
      n.f2.accept(this, argu);
      printflag = false;
      n.f3.accept(this, argu);

      ir.append(" HLOAD " + vt + " " + paddr + " " + "0 \n");

      // System.out.println(currmethod + " " + currclass);
      //System.out.println(pmname + " "+mtdname + " "+ currclass+ " "+currmethod);
      
      ir.append(" HLOAD " + fun + " " + vt + " " + 4 * classes.get(pmname).methods.get(mtdname).offset + "\n");

      ir.append(" RETURN\n");
      ir.append(" CALL\n");
      ir.append(fun + "\n");
      ir.append("( " + paddr + "\n");

      n.f4.accept(this, argu);
      ir.append(")\n");
      n.f5.accept(this, argu);

      ir.append(" END\n");

      _ret = classes.get(pmname).methods.get(mtdname).returnType;

      return _ret;
   }

   /**
    * left to be done
    * f0 -> Expression()
    * f1 -> ( ExpressionRest() )*
    */
   @Override
   public Object visit(ExpressionList n, Object argu) {
      Object _ret = null;
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      return _ret;
   }

   /**
    * left to be done
    * f0 -> ","
    * f1 -> Expression()
    */
   @Override
   public Object visit(ExpressionRest n, Object argu) {
      Object _ret = null;
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      return _ret;
   }

   /**
    * f0 -> IntegerLiteral()
    * | TrueLiteral()
    * | FalseLiteral()
    * | Identifier()
    * | ThisExpression()
    * | ArrayAllocationExpression()
    * | AllocationExpression()
    * | NotExpression()
    * | BracketExpression()
    */
   @Override
   public Object visit(PrimaryExpression n, Object argu) {
      // Object _ret = null;
      return n.f0.accept(this, argu);
      // return _ret;
   }

   /**
    * f0 -> <INTEGER_LITERAL>
    */
   public Object visit(IntegerLiteral n, Object argu) {
      Object _ret = null;
      n.f0.accept(this, argu);
      ir.append(n.f0.toString() + "\n");
      return "int";
   }

   /**
    * f0 -> "true"
    */
   @Override
   public Object visit(TrueLiteral n, Object argu) {
      Object _ret = null;
      n.f0.accept(this, argu);
      ir.append(" 1 " + "\n");
      return "boolean";
   }

   /**
    * f0 -> "false"
    */
   @Override
   public Object visit(FalseLiteral n, Object argu) {
      Object _ret = null;
      n.f0.accept(this, argu);
      ir.append(" 0 " + "\n");
      return _ret;
   }

   /**
    * f0 -> <IDENTIFIER>
    */
   @Override
   public Object visit(Identifier n, Object argu) {
      Object _ret = null;
      n.f0.accept(this, argu);
      String vname = (String) n.f0.toString();
      // if(vname.equals("num"))
      // {
      // ir.append(printflag+"##### \n");
      // }
      if (!printflag) {
         if (currmethod != null && tempreg.get(vname) != null) {
            // System.out.println("hi"+ tempreg.get(vname));
            ir.append(tempreg.get(vname) + "\n");
         } else if (currmethod != null) {
            // System.out.println(currmethod);
            ir.append(" BEGIN\n");
            String nt = newtempcounter();
            // ir.append("HLOAD " + nt+ " "
            // System.out.println(currclass + " " + vname + " ##########\n");
            ir.append(
                  " HLOAD " + nt + " TEMP 0 " + 4 * (1 + getoffset(currclass, vname)) + "\n");
            ir.append(" RETURN " + nt + "\n");
            ir.append(" END \n");
         }
      }
      _ret=getretType(vname);
      return _ret;
      // _ret=
      // return _ret;
   }







   /**
    * f0 -> "this"
    */
   @Override
   public Object visit(ThisExpression n, Object argu) {
      n.f0.accept(this, argu);
      ir.append(" BEGIN\n");
      String thisvar = newtempcounter();
      ir.append(" MOVE   " + thisvar + " TEMP 0  \n");
      ir.append(" RETURN\n");
      ir.append(thisvar + "\n");
      ir.append(" END\n");

      return currclass;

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
      Object _ret = null;
      n.f0.accept(this, argu);
      n.f1.accept(this, argu);
      n.f2.accept(this, argu);
      String ptr = newtempcounter();
      String sizeptr = newtempcounter();
      // String[] hi = ptr.split(" ");
      // String[] hi2 = sizeptr.split(" ");
      ir.append(" BEGIN \n");
      ir.append(" MOVE  " + ptr + "\n");
      ir.append(" HALLOCATE \n");
      ir.append(" BEGIN \n");
      ir.append("MOVE " + sizeptr + " PLUS 4 TIMES 4\n");
      n.f3.accept(this, argu);
      ir.append(" RETURN\n");
      ir.append(sizeptr  + "\n");
      ir.append("END \n");
      ir.append("HSTORE " + ptr + " 0 " + sizeptr + "\n");

      String itr = newtempcounter();
      String[] itrspl = itr.split(" ");
      ir.append("MOVE " + itr + " 4\n");

     String  lab1=" L"+labelCounter++;
     String lab2=" L"+labelCounter++;

      ir.append(lab1 + '\n');
      ir.append("NOOP \n");

      ir.append("CJUMP MINUS 1 \n");
      ir.append("LE " + sizeptr + " " + itr +"\n");
      ir.append(lab2 + '\n');

      String temp_ptr = newtempcounter();
      String[] hi3 = temp_ptr.split(" ");

      ir.append(" MOVE " + temp_ptr + " PLUS " + ptr + " " + itr + '\n');
      ir.append(" HSTORE " + temp_ptr + " " + "0" + "0 \n");
      ir.append(" MOVE " + itr + " PLUS " + itr + " 4\n");

      ir.append(" JUMP " + lab1 + '\n');

      ir.append(lab2 + "\n");
      ir.append(" NOOP\n");

      n.f4.accept(this, argu);

      ir.append(" RETURN\n");
      ir.append(ptr +"\n");
      ir.append(" END\n");
      return "int[]";
   }

   /**
    * f0 -> "new"
    * f1 -> Identifier()
    * f2 -> "("
    * f3 -> ")"
    */
   @Override
   public Object visit(AllocationExpression n, Object argu) {
      Object _ret = null;
      n.f0.accept(this, argu);
      // n.f1.accept(this, argu);
      String obj = newtempcounter();
      String vt = newtempcounter();

      // split by comma into a String[]
      // String[] hi = obj.split(" ");

      // String[] hi2 = vt.split(" ");

      String classname = n.f1.f0.toString();
      int sizetoallloc = (classes.get(classname).finalfields.size() + 1) * 4;
      int sizeofmethods = (classes.get(classname).finalmethods.size()) * 4;
      ir.append(" BEGIN \n");
      ir.append(
            "MOVE " + obj + " HALLOCATE  " + sizetoallloc + "\n");
      ir.append("MOVE " + vt + " HALLOCATE " + sizeofmethods + "\n");

      int j = 0;
      for (var entry : classes.get(classname).finalmethods.entrySet()) {
         String methodName = entry.getKey();
         ir.append("HSTORE  "
               + vt
               + " "
               + (j * 4)
               + " "
               + classes.get(classname).wherethismethodcamefrom.get(methodName)
               + "_"
               + methodName
               + "\n");
         j++;
      }

      ir.append("HSTORE  " + obj + " 0  " + vt + "\n");
      for (int i = 1; i <= classes.get(classname).finalfields.size(); i++) {
         ir.append("HSTORE  " + obj + " " + (i * 4) + " 0" + "\n");
      }
      ir.append("RETURN  " + obj + "\n");
      ir.append("END \n");
      n.f2.accept(this, argu);
      n.f3.accept(this, argu);
      // System.out.println(n.f1.f0.toString());
      _ret = n.f1.f0.toString();
      // System.out.println(_ret);
      return _ret;
   }

   /**
    * f0 -> "!"
    * f1 -> Expression()
    */
   @Override
   public Object visit(NotExpression n, Object argu) {
      Object _ret = null;
      n.f0.accept(this, argu);
      ir.append(" MINUS 1 \n");
      n.f1.accept(this, argu);
      return _ret;
   }

   /**
    * f0 -> "("
    * f1 -> Expression()
    * f2 -> ")"
    */
   @Override
   public Object visit(BracketExpression n, Object argu) {
      Object _ret = null;
      n.f0.accept(this, argu);
      _ret = n.f1.accept(this, argu);
      n.f2.accept(this, argu);
      return _ret;
   }

}
