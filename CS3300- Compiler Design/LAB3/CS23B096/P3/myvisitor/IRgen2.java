package myvisitor;

import syntaxtree.*;
import visitor.GJDepthFirst;
import java.util.*;

public class IRgen2 extends GJDepthFirst<Object, Object> {

   public Map<String, ClassParameters> classes;
   public Map<String, String> tempreg = new HashMap<>(); // Maps local var names to TEMP names
   public int tempCounter = 20;
   public int labelCounter = 0;

   String currclass = null;
   String currmethod = null;

   public StringBuilder ir = new StringBuilder();

   public IRgen2(Map<String, ClassParameters> symboltable) {
      this.classes = symboltable;
   }

   private String newTemp() {
      return "TEMP " + (tempCounter++);
   }

   private String newLabel() {
      return "L" + (labelCounter++);
   }

   public String getIR() {
      return ir.toString();
   }
   
    String getIdentifierType(String identifierName){
      if(currclass == null || currmethod == null) return "";
      
      ClassParameters currentClass = classes.get(currclass);
      MethodParameters currentMethod = currentClass.finalmethods.get(currmethod);

      if(currentMethod.fields.containsKey(identifierName)) {
         return currentMethod.fields.get(identifierName);
      }
      else if(currentMethod.parameters.containsKey(identifierName)) {
         return currentMethod.parameters.get(identifierName);
      }
      else if(currentClass.finalfields.containsKey(identifierName)) {
         return currentClass.finalfields.get(identifierName).type;
      }
      return "";
   }

   public Object visit(NodeList n, Object argu) {
      for (Enumeration<Node> e = n.elements(); e.hasMoreElements();) {
         e.nextElement().accept(this, argu);
      }
      return null;
   }

   public Object visit(NodeListOptional n, Object argu) {
      if (n.present()) {
         for (Enumeration<Node> e = n.elements(); e.hasMoreElements();) {
            e.nextElement().accept(this, argu);
         }
      }
      return null;
   }

   public Object visit(NodeOptional n, Object argu) {
      if (n.present())
         return n.node.accept(this, argu);
      else
         return null;
   }

   @Override
   public Object visit(MainClass n, Object argu) {
      ir.append("MAIN\n");
      currclass = n.f1.f0.toString();
      currmethod = "main";
      n.f14.accept(this, argu);
      ir.append("END\n");
      currmethod = null;
      currclass = null;
      return null;
   }

   @Override
   public Object visit(ClassDeclaration n, Object argu) {
      currclass = n.f1.f0.toString();
      n.f4.accept(this, argu);
      currclass = null;
      return null;
   }

   @Override
   public Object visit(ClassExtendsDeclaration n, Object argu) {
      currclass = n.f1.f0.toString();
      n.f6.accept(this, argu);
      currclass = null;
      return null;
   }

   public Object visit(VarDeclaration n, Object argu) {
      String varName = n.f1.f0.toString();
      tempreg.put(varName, newTemp());
      return null;
   }

   @Override
   public Object visit(MethodDeclaration n, Object argu) {
      currmethod = n.f2.f0.toString();
      MethodParameters mp = classes.get(currclass).finalmethods.get(currmethod);
      int numArgs = mp.parameters.size() + 1;

      ir.append("\n" + currclass + "_" + currmethod + " [ " + numArgs + " ]\n");
      ir.append("BEGIN\n");
      
      tempreg = new HashMap<>();
      int paramTempIdx = 1;
      for (String paramName : mp.parameters.keySet()) {
          tempreg.put(paramName, "TEMP " + paramTempIdx++);
      }

      n.f7.accept(this, argu);
      n.f8.accept(this, argu);

      String returnTemp = (String) n.f10.accept(this, argu);
      ir.append("    RETURN " + returnTemp + "\n");
      
      ir.append("END\n");
      currmethod = null;
      return null;
   }

   @Override
   public Object visit(AssignmentStatement n, Object argu) {
      String rhsTemp = (String) n.f2.accept(this, argu);
      String varName = n.f0.f0.toString();

      if (tempreg.containsKey(varName)) {
         String lhsTemp = tempreg.get(varName);
         ir.append("    MOVE " + lhsTemp + " " + rhsTemp + "\n");
      } else {
         int offset = 4 * (1 + classes.get(currclass).finalfields.get(varName).offset);
         ir.append("    HSTORE TEMP 0 " + offset + " " + rhsTemp + "\n");
      }
      return null;
   }

   @Override
   public Object visit(ArrayAssignmentStatement n, Object argu) {
      String arrayTemp = (String) n.f0.accept(this, argu);
      String indexTemp = (String) n.f2.accept(this, argu);
      String valueTemp = (String) n.f5.accept(this, argu);
      
      String errorLabel = newLabel();
      String okLabel = newLabel();
      
      // --- BOUNDS CHECK START ---
      String isNonNegative = newTemp();
      ir.append("    MOVE " + isNonNegative + " LE 0 " + indexTemp + "\n");
      ir.append("    CJUMP " + isNonNegative + " " + errorLabel + "\n");
      
      String lengthTemp = newTemp();
      ir.append("    HLOAD " + lengthTemp + " " + arrayTemp + " 0\n");
      String isWithinBounds = newTemp();
      ir.append("    MOVE " + isWithinBounds + " LT " + indexTemp + " " + lengthTemp + "\n");
      ir.append("    CJUMP " + isWithinBounds + " " + errorLabel + "\n");
      // --- BOUNDS CHECK END ---
      
      ir.append(okLabel + "\n");
      String offsetTemp = newTemp();
      ir.append("    MOVE " + offsetTemp + " TIMES 4 PLUS " + indexTemp + " 1\n");
      String addrTemp = newTemp();
      ir.append("    MOVE " + addrTemp + " PLUS " + arrayTemp + " " + offsetTemp + "\n");
      ir.append("    HSTORE " + addrTemp + " 0 " + valueTemp + "\n");
      String endLabel = newLabel();
      ir.append("    JUMP " + endLabel + "\n");

      ir.append(errorLabel + "\n");
      ir.append("    ERROR\n");
      
      ir.append(endLabel + "\n");
      ir.append("    NOOP\n");

      return null;
   }

   @Override
   public Object visit(IfStatement n, Object argu) {
      n.f0.accept(this, argu);
      return null;
   }

   @Override
   public Object visit(IfthenStatement n, Object argu) {
       String endLabel = newLabel();
       String condTemp = (String) n.f2.accept(this, argu);
       ir.append("    CJUMP " + condTemp + " " + endLabel + "\n");
       n.f4.accept(this, argu);
       ir.append(endLabel + "\n");
       ir.append("    NOOP\n");
       return null;
   }

   @Override
   public Object visit(IfthenElseStatement n, Object argu) {
      String elseLabel = newLabel();
      String endLabel = newLabel();
      
      String condTemp = (String) n.f2.accept(this, argu);
      ir.append("    CJUMP " + condTemp + " " + elseLabel + "\n");
      
      n.f4.accept(this, argu);
      ir.append("    JUMP " + endLabel + "\n");
      
      ir.append(elseLabel + "\n");
      n.f6.accept(this, argu);
      
      ir.append(endLabel + "\n");
      ir.append("    NOOP\n");
      return null;
   }
   
   @Override
   public Object visit(WhileStatement n, Object argu) {
      String startLabel = newLabel();
      String endLabel = newLabel();
      
      ir.append(startLabel + "\n");
      String condTemp = (String) n.f2.accept(this, argu);
      ir.append("    CJUMP " + condTemp + " " + endLabel + "\n");
      
      n.f4.accept(this, argu);
      ir.append("    JUMP " + startLabel + "\n");
      
      ir.append(endLabel + "\n");
      ir.append("    NOOP\n");
      return null;
   }

   @Override
   public Object visit(PrintStatement n, Object argu) {
      String tempToPrint = (String) n.f2.accept(this, argu);
      ir.append("    PRINT " + tempToPrint + "\n");
      return null;
   }

   @Override
   public Object visit(Expression n, Object argu) {
       return n.f0.accept(this, argu);
   }

    @Override
    public Object visit(AndExpression n, Object argu) {
        String t1 = (String) n.f0.accept(this, argu);
        String t2 = (String) n.f2.accept(this, argu);
        String resultTemp = newTemp();
        ir.append("    MOVE " + resultTemp + " TIMES " + t1 + " " + t2 + "\n");
        return resultTemp;
    }

    @Override
    public Object visit(OrExpression n, Object argu) {
        String t1 = (String) n.f0.accept(this, argu);
        String t2 = (String) n.f2.accept(this, argu);
        String resultTemp = newTemp();
        String plusTemp = newTemp();
        ir.append("    MOVE " + plusTemp + " PLUS " + t1 + " " + t2 + "\n");
        ir.append("    MOVE " + resultTemp + " NE " + plusTemp + " 0\n");
        return resultTemp;
    }

    @Override
    public Object visit(neqExpression n, Object argu) {
        String t1 = (String) n.f0.accept(this, argu);
        String t2 = (String) n.f2.accept(this, argu);
        String resultTemp = newTemp();
        ir.append("    MOVE " + resultTemp + " NE " + t1 + " " + t2 + "\n");
        return resultTemp;
    }
   
   @Override
   public Object visit(AddExpression n, Object argu) {
      String t1 = (String) n.f0.accept(this, argu);
      String t2 = (String) n.f2.accept(this, argu);
      String resultTemp = newTemp();
      ir.append("    MOVE " + resultTemp + " PLUS " + t1 + " " + t2 + "\n");
      return resultTemp;
   }
   
   @Override
   public Object visit(MinusExpression n, Object argu) {
      String t1 = (String) n.f0.accept(this, argu);
      String t2 = (String) n.f2.accept(this, argu);
      String resultTemp = newTemp();
      ir.append("    MOVE " + resultTemp + " MINUS " + t1 + " " + t2 + "\n");
      return resultTemp;
   }

   @Override
   public Object visit(TimesExpression n, Object argu) {
      String t1 = (String) n.f0.accept(this, argu);
      String t2 = (String) n.f2.accept(this, argu);
      String resultTemp = newTemp();
      ir.append("    MOVE " + resultTemp + " TIMES " + t1 + " " + t2 + "\n");
      return resultTemp;
   }
   
   @Override
   public Object visit(CompareExpression n, Object argu) {
      String t1 = (String) n.f0.accept(this, argu);
      String t2 = (String) n.f2.accept(this, argu);
      String resultTemp = newTemp();
      ir.append("    MOVE " + resultTemp + " LE " + t1 + " " + t2 + "\n");
      return resultTemp;
   }

   @Override
   public Object visit(ArrayLookup n, Object argu) {
      String arrayTemp = (String) n.f0.accept(this, argu);
      String indexTemp = (String) n.f2.accept(this, argu);
      String resultTemp = newTemp();
      
      String errorLabel = newLabel();
      String okLabel = newLabel();
      
      // --- BOUNDS CHECK START ---
      String isNonNegative = newTemp();
      ir.append("    MOVE " + isNonNegative + " LE 0 " + indexTemp + "\n");
      ir.append("    CJUMP " + isNonNegative + " " + errorLabel + "\n");
      
      String lengthTemp = newTemp();
      ir.append("    HLOAD " + lengthTemp + " " + arrayTemp + " 0\n");
      String isWithinBounds = newTemp();
      ir.append("    MOVE " + isWithinBounds + " LT " + indexTemp + " " + lengthTemp + "\n");
      ir.append("    CJUMP " + isWithinBounds + " " + errorLabel + "\n");
      // --- BOUNDS CHECK END ---

      ir.append(okLabel + "\n");
      String offsetTemp = newTemp();
      ir.append("    MOVE " + offsetTemp + " TIMES 4 PLUS " + indexTemp + " 1\n");
      String addrTemp = newTemp();
      ir.append("    MOVE " + addrTemp + " PLUS " + arrayTemp + " " + offsetTemp + "\n");
      ir.append("    HLOAD " + resultTemp + " " + addrTemp + " 0\n");
      String endLabel = newLabel();
      ir.append("    JUMP " + endLabel + "\n");

      ir.append(errorLabel + "\n");
      ir.append("    ERROR\n");
      
      ir.append(endLabel + "\n");
      ir.append("    NOOP\n");

      return resultTemp;
   }

   @Override
   public Object visit(ArrayLength n, Object argu) {
      String arrayTemp = (String) n.f0.accept(this, argu);
      String resultTemp = newTemp();
      ir.append("    HLOAD " + resultTemp + " " + arrayTemp + " 0\n");
      return resultTemp;
   }

   @Override
   public Object visit(MessageSend n, Object argu) {
        String objectTemp = (String) n.f0.accept(this, argu);
        String objectType = getPrimaryExpressionType(n.f0);

        String methodName = n.f2.f0.toString();
        int offset = 4 * classes.get(objectType).finalmethods.get(methodName).offset;
        
        String vtableTemp = newTemp();
        String methodPtrTemp = newTemp();
        ir.append("    HLOAD " + vtableTemp + " " + objectTemp + " 0\n");
        ir.append("    HLOAD " + methodPtrTemp + " " + vtableTemp + " " + offset + "\n");
        
        List<String> argTemps = new ArrayList<>();
        if (n.f4.present()) {
            n.f4.accept(this, argTemps);
        }
        
        StringBuilder argString = new StringBuilder();
        for(String argTemp : argTemps){
            argString.append(argTemp).append(" ");
        }

        String resultTemp = newTemp();
        ir.append("    MOVE " + resultTemp + " CALL " + methodPtrTemp + " ( " + objectTemp + " " + argString.toString() + ")\n");
        return resultTemp;
   }

   @Override
   public Object visit(ExpressionList n, Object argu) {
        @SuppressWarnings("unchecked")
        List<String> argTemps = (List<String>) argu;
        String expTemp = (String) n.f0.accept(this, argu);
        argTemps.add(expTemp);
        n.f1.accept(this, argu);
        return null;
   }

   @Override
    public Object visit(ExpressionRest n, Object argu) {
        @SuppressWarnings("unchecked")
        List<String> argTemps = (List<String>) argu;
        String expTemp = (String) n.f1.accept(this, argu);
        argTemps.add(expTemp);
        return null;
    }

   @Override
   public Object visit(PrimaryExpression n, Object argu) {
     return n.f0.accept(this, argu);
   }

   public Object visit(IntegerLiteral n, Object argu) {
      String temp = newTemp();
      ir.append("    MOVE " + temp + " " + n.f0.toString() + "\n");
      return temp;
   }

   @Override
   public Object visit(TrueLiteral n, Object argu) {
      String temp = newTemp();
      ir.append("    MOVE " + temp + " 1\n");
      return temp;
   }

   @Override
   public Object visit(FalseLiteral n, Object argu) {
      String temp = newTemp();
      ir.append("    MOVE " + temp + " 0\n");
      return temp;
   }

   @Override
   public Object visit(Identifier n, Object argu) {
      String varName = n.f0.toString();
      if (tempreg.containsKey(varName)) {
         return tempreg.get(varName);
      } else {
         String resultTemp = newTemp();
         int offset = 4 * (1 + classes.get(currclass).finalfields.get(varName).offset);
         ir.append("    HLOAD " + resultTemp + " TEMP 0 " + offset + "\n");
         return resultTemp;
      }
   }

   @Override
   public Object visit(ThisExpression n, Object argu) {
      return "TEMP 0";
   }

    @Override
    public Object visit(ArrayAllocationExpression n, Object argu) {
       String sizeTemp = (String) n.f3.accept(this, argu);
       String ptrTemp = newTemp();
       
       String bytesTemp = newTemp();
       ir.append("    MOVE " + bytesTemp + " TIMES 4 PLUS " + sizeTemp + " 1\n");
       ir.append("    MOVE " + ptrTemp + " HALLOCATE " + bytesTemp + "\n");
       ir.append("    HSTORE " + ptrTemp + " 0 " + sizeTemp + "\n");
       return ptrTemp;
    }

   @Override
   public Object visit(AllocationExpression n, Object argu) {
      String className = n.f1.f0.toString();
      ClassParameters cp = classes.get(className);
      
      int objSize = 4 * (cp.finalfields.size() + 1);
      int vtableSize = 4 * cp.finalmethods.size();

      String objPtr = newTemp();
      String vtablePtr = newTemp();
      
      ir.append("    MOVE " + objPtr + " HALLOCATE " + objSize + "\n");
      ir.append("    MOVE " + vtablePtr + " HALLOCATE " + vtableSize + "\n");

      for (MethodParameters mp : cp.finalmethods.values()) {
         // Updated to use mp.methodName based on your provided code
         String methodLabel = classes.get(className).wherethismethodcamefrom.get(mp.methodName) + "_" + mp.methodName;
         ir.append("    HSTORE " + vtablePtr + " " + (mp.offset * 4) + " " + methodLabel + "\n");
      }
      
      ir.append("    HSTORE " + objPtr + " 0 " + vtablePtr + "\n");
      for (int i = 0; i < cp.finalfields.size(); i++) {
         ir.append("    HSTORE " + objPtr + " " + ((i + 1) * 4) + " 0\n");
      }
      return objPtr;
   }

   @Override
   public Object visit(NotExpression n, Object argu) {
      String expTemp = (String) n.f1.accept(this, argu);
      String resultTemp = newTemp();
      ir.append("    MOVE " + resultTemp + " MINUS 1 " + expTemp + "\n");
      return resultTemp;
   }

   @Override
   public Object visit(BracketExpression n, Object argu) {
      return n.f1.accept(this, argu);
   }

    private String getPrimaryExpressionType(PrimaryExpression n) {
        Node choice = n.f0.choice;
        if (choice instanceof Identifier) {
            return getIdentifierType(((Identifier) choice).f0.toString());
        }
        if (choice instanceof ThisExpression) {
            return this.currclass;
        }
        if (choice instanceof AllocationExpression) {
            return ((AllocationExpression) choice).f1.f0.toString();
        }
        if (choice instanceof ArrayAllocationExpression) {
            return "int[]";
        }
        if (choice instanceof BracketExpression) {
            return "Object";
        }
        return "Object";
    }
}
