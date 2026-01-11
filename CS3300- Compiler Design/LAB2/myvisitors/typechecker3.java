package myvisitors;

import syntaxtree.*;
import visitor.GJDepthFirst;
import java.util.*;

public class typechecker3 extends GJDepthFirst<Object, Object> {

    public Map<String, ClassParameters> classes;
    String currentClassName = null;
    String currentMethodName = null;
    ClassParameters currentClass = null;
    MethodParameters currentMethod = null;
    int flag=0;
    String lambdapresentsomewhere=null;
    String lst=null;

    public typechecker3(Map<String, ClassParameters> classes) {
        this.classes = classes;
    }

    private String getVariableType(String varName) {
        if (currentMethod != null && currentMethod.localVars.containsKey(varName)) {
            return currentMethod.localVars.get(varName);
        }
        if (currentMethod != null && currentMethod.parameters.containsKey(varName)) {
            return currentMethod.parameters.get(varName);
        }
        if (currentClass != null && currentClass.fields.containsKey(varName)) {
            return currentClass.fields.get(varName);
        }

        String parentName = currentClass != null ? currentClass.parentClassName : null;
        while (parentName != null) {
            ClassParameters parentClass = classes.get(parentName);
            if (parentClass.fields.containsKey(varName)) {
                return parentClass.fields.get(varName);
            }
            if (parentClass.methods.containsKey(varName)) {
                return parentClass.methods.get(varName).returnType;
            }
            parentName = parentClass.parentClassName;
        }

        if(this.classes.get(varName)!=null)
        {
            return varName;
        }
        System.out.println("Symbol not found");
        System.exit(0);
        return null;
    }

    private boolean isSubtype(String subclassName, String superclassName) {
        if (subclassName == null || superclassName == null) {
            return false;
        }
        if (subclassName.equals(superclassName)) {
            return true;
        }

        ClassParameters subClass = classes.get(subclassName);
        while (subClass != null) {
            if (subClass.parentClassName != null && subClass.parentClassName.equals(superclassName)) {
                return true;
            }
            subClass = classes.get(subClass.parentClassName);
        }
        return false;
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

        currentClassName = n.f1.f0.toString();

        currentClass = classes.get(currentClassName);
        currentMethodName = "main";
        currentMethod = currentClass.methods.get(currentMethodName);

        n.f0.accept(this, argu);
        n.f1.accept(this, "class");
        n.f2.accept(this, argu);
        n.f3.accept(this, argu);
        n.f4.accept(this, argu);
        n.f5.accept(this, argu);
        n.f6.accept(this, argu);
        n.f7.accept(this, argu);
        n.f8.accept(this, argu);
        n.f9.accept(this, argu);
        n.f10.accept(this, argu);
        n.f11.accept(this, "field");
        n.f12.accept(this, argu);
        n.f13.accept(this, argu);
        n.f14.accept(this, argu);
        n.f15.accept(this, argu);
        n.f16.accept(this, argu);

        currentClassName = null;
        currentMethodName = null;
        currentClass = null;
        currentMethod = null;

        return null;
    }

    /**
     * f0 -> ClassDeclaration()
     * | ClassExtendsDeclaration()
     */
    @Override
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
        currentClassName = n.f1.f0.toString();
        currentClass = classes.get(currentClassName);
        n.f0.accept(this, argu);
        n.f1.accept(this, "class");
        n.f2.accept(this, argu);
        n.f3.accept(this, argu);
        n.f4.accept(this, argu);
        n.f5.accept(this, argu);
        currentClass=null;
        currentClassName=null;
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

        currentClassName = n.f1.f0.toString();
        currentClass = classes.get(currentClassName);

        String parclassname = n.f3.f0.toString();

        if (this.classes.get(currentClassName).parentClassName != parclassname) {
            //System.out.println("The parent does not match the actual parent class.\n");
            System.out.println("Symbol not found");
            System.exit(0);
        }

        n.f0.accept(this, argu);
        n.f1.accept(this, "class");
        n.f2.accept(this, argu);
        n.f3.accept(this, "class");
        n.f4.accept(this, argu);
        n.f5.accept(this, argu);
        n.f6.accept(this, argu);
        n.f7.accept(this, argu);

        currentClassName = null;
        currentClass = null;

        return null;
    }

    /**
     * f0 -> Type()
     * f1 -> Identifier()
     * f2 -> ";"
     */
    @Override
    public Object visit(VarDeclaration n, Object argu) {
        Object _ret = null;

        n.f0.accept(this, "class");
        n.f1.accept(this, "field");
        if(n.f0.f0.choice instanceof Identifier){
            String className = ((Identifier)(n.f0.f0.choice)).f0.toString();
            if (!this.classes.containsKey(className)){
                System.out.println("Symbol not found");
                System.exit(0);
            }
        }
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
     **/

     @Override
     public Object visit(MethodDeclaration n, Object argu) {
 
         currentMethodName = n.f2.f0.toString();
         currentMethod = currentClass.methods.get(currentMethodName);
 
         n.f0.accept(this, argu);
         String expectedReturnType = (String) n.f1.accept(this, "class");
         
        
        
         n.f2.accept(this, "method");
         n.f3.accept(this, argu);
         n.f4.accept(this, argu);
         n.f5.accept(this, argu);
         n.f6.accept(this, argu);
         n.f7.accept(this, argu);
         n.f8.accept(this, argu);
         n.f9.accept(this, argu);
         
         String actualReturnType = (String) n.f10.accept(this, argu);
 
         if (!isSubtype(actualReturnType, expectedReturnType)) {
            // System.out.println("Type Error: Return type mismatch in method '" + currentMethodName + "'. Expected: "
                    // + expectedReturnType + ", Found: " + actualReturnType);
                    System.out.println("Type error");
             System.exit(0);
         }
 
         n.f11.accept(this, argu);
         n.f12.accept(this, argu);
 
         currentMethodName = null;
         currentMethod = null;
 
         return null;
     }

    /**
     * f0 -> FormalParameter()
     * f1 -> ( FormalParameterRest() )*
     */
    @Override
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
        n.f0.accept(this, "class");
        n.f1.accept(this, "field");
        return _ret;
    }

    /**
     * f0 -> ","
     * f1 -> FormalParameter()
     */
    @Override
    public Object visit(FormalParameterRest n, Object argu) {
        Object _ret = null;
        n.f0.accept(this, argu);
        n.f1.accept(this, argu);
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

        Object _ret = n.f0.accept(this, argu);
        // System.out.println(_ret);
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
        return "int[]";
    }

    /**
     * f0 -> "boolean"
     */
    @Override
    public Object visit(BooleanType n, Object argu) {
        n.f0.accept(this, argu);
        return "boolean";
    }

    /**
     * f0 -> "int"
     */
    @Override
    public Object visit(IntegerType n, Object argu) {
        n.f0.accept(this, argu);
        return "int";
    }

    /**
     * f0 -> Block()
     * | AssignmentStatement()
     * | ArrayAssignmentStatement()
     * | IfStatement()
     * | WhileStatement()
     * | PrintStatement()
     */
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

   /**
     * f0 -> Identifier()
     * f1 -> "="
     * f2 -> Expression()
     * f3 -> ";"
     */
    @Override
    public Object visit(AssignmentStatement n, Object argu) {
        String idType = getVariableType(n.f0.f0.toString());
        
        if (idType.contains("#")) {
            lambdapresentsomewhere = idType;
        }

        String exprType = (String) n.f2.accept(this, argu);

        lambdapresentsomewhere = null;

        if (!isSubtype(exprType, idType)) {
            System.out.println("Type error");
            System.exit(0);
        }

        return null;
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
        String idType = getVariableType(n.f0.f0.toString());
        if (!idType.equals("int[]")) {
            //System.out.println("Type Error: Variable '" + n.f0.f0.toString() + "' is not an integer array.");
            System.out.println("Type error");
            System.exit(0);
        }
        n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        String indexType = (String) n.f2.accept(this, argu);
        if (!indexType.equals("int")) {
           // System.out.println("Type Error: Array index must be an integer, found '" + indexType + "'.");
           System.out.println("Type error");
            System.exit(0);
        }
        n.f3.accept(this, argu);
        n.f4.accept(this, argu);
        String valueType = (String) n.f5.accept(this, argu);
        if (!valueType.equals("int")) {
           // System.out.println("Type Error: Array assignment value must be an integer, found '" + valueType + "'.");
           System.out.println("Type error");
            System.exit(0);
        }
        n.f6.accept(this, argu);

        return null;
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
        n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        String conditionType = (String) n.f2.accept(this, argu);
        if (!conditionType.equals("boolean")) {
            //System.out.println("Type Error: If condition must be of type boolean, found '" + conditionType + "'.");
            System.out.println("Type error");
            System.exit(0);
        }
        n.f3.accept(this, argu);
        n.f4.accept(this, argu);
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
        n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        String conditionType = (String) n.f2.accept(this, argu);
        if (!conditionType.equals("boolean")) {
           // System.out.println("Type Error: If condition must be of type boolean, found '" + conditionType + "'.");
           System.out.println("Type error");
            System.exit(0);
        }
        n.f3.accept(this, argu);
        n.f4.accept(this, argu);
        n.f5.accept(this, argu);
        n.f6.accept(this, argu);
        return null;
    }

    /**
     * f0 -> "while"
     * f1 -> "("parentName
     * f2 -> Expression()
     * f3 -> ")"
     * f4 -> Statement()
     */

    @Override
    public Object visit(WhileStatement n, Object argu) {
        n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        String conditionType = (String) n.f2.accept(this, argu);
        if (!conditionType.equals("boolean")) {
            //System.out.println("Type Error: While condition must be of type boolean, found '" + conditionType + "'.");
            System.out.println("Type error");
            System.exit(0);
        }
        n.f3.accept(this, argu);
        n.f4.accept(this, argu);
        return null;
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
        n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        Object exprResult = n.f2.accept(this, argu);
        //System.out.println(exprResult);
        // System.out.println(exprResult);
        if (exprResult == null || !((String) exprResult).equals("int")) {
            //System.out.println(
                    //"Type Error: Print statement argument must be of type integer, found '" + exprResult + "'.");
                    System.out.println("Type error");
            System.exit(0);
        }
        n.f3.accept(this, argu);
        n.f4.accept(this, argu);
        return null;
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

        Object _ret = n.f0.accept(this, argu);
        return _ret;
    }

    /**
     * f0 -> PrimaryExpression()
     * f1 -> "&&"
     * f2 -> PrimaryExpression()
     */

    @Override
    public Object visit(AndExpression n, Object argu) {
        String type1 = (String) n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        String type2 = (String) n.f2.accept(this, argu);
        if (!type1.equals("boolean") || !type2.equals("boolean")) {
            //System.out.println("Type Error: Logical AND operands must be of type boolean. Found '" + type1 + "' and '"
                   // + type2 + "'.");
                   System.out.println("Type error");
            System.exit(0);
        }
        return "boolean";
    }

    /**
     * f0 -> PrimaryExpression()
     * f1 -> "||"
     * f2 -> PrimaryExpression()
     */

    @Override
    public Object visit(OrExpression n, Object argu) {
        String type1 = (String) n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        String type2 = (String) n.f2.accept(this, argu);
        if (!type1.equals("boolean") || !type2.equals("boolean")) {
            //System.out.println("Type Error: Logical OR operands must be of type boolean. Found '" + type1 + "' and '"
                   // + type2 + "'.");
                   System.out.println("Type error");
            System.exit(0);
        }
        return "boolean";
    }

    /**
     * f0 -> PrimaryExpression()
     * f1 -> "<="
     * f2 -> PrimaryExpression()
     */

    @Override
    public Object visit(CompareExpression n, Object argu) {
        String type1 = (String) n.f0.accept(this, argu);
        //System.out.println(n.f0.f0.toString());
        n.f1.accept(this, argu);
        String type2 = (String) n.f2.accept(this, argu);
        //System.out.println(type1+" "+type2);
        if (!type1.equals("int") || !type2.equals("int")) {
            //System.out.println("Type Error: Comparison operands must be of type integer. Found '" + type1 + "' and '"
                    //+ type2 + "'.");
                    System.out.println("Type error");
            System.exit(0);
        }
        return "boolean";
    }

    /**
     * f0 -> PrimaryExpression()
     * f1 -> "!="
     * f2 -> PrimaryExpression()
     */

    @Override
    public Object visit(neqExpression n, Object argu) {
        String type1 = (String) n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        String type2 = (String) n.f2.accept(this, argu);
        if (!isSubtype(type1, type2)) {
           // System.out.println("Type Error: Not-equal operands must have the same type. Found '" + type1 + "' and '"
                   // + type2 + "'.");
                   System.out.println("Type error");
            System.exit(0);
        }
        return "boolean";
    }

    /**
     * f0 -> PrimaryExpression()
     * f1 -> "+"
     * f2 -> PrimaryExpression()
     */

    @Override
    public Object visit(AddExpression n, Object argu) {
        String type1 = (String) n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        String type2 = (String) n.f2.accept(this, argu);
        if(type1==null || type2==null)
        {
            System.out.println("Symbol not found");
        }
        if (!type1.equals("int") || !type2.equals("int")) {
            //System.out.println("Type Error: Addition operands must be of type integer. Found '" + type1 + "' and '"
                    //+ type2 + "'.");
                    System.out.println("Type error");
            System.exit(0);
        }
        return "int";
    }

    /**
     * f0 -> PrimaryExpression()
     * f1 -> "-"
     * f2 -> PrimaryExpression()
     */

    @Override
    public Object visit(MinusExpression n, Object argu) {
        String type1 = (String) n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        String type2 = (String) n.f2.accept(this, argu);
        if (!type1.equals("int") || !type2.equals("int")) {
            //System.out.println("Type Error: Subtraction operands must be of type integer. Found '" + type1 + "' and '"
                    //+ type2 + "'.");
                    System.out.println("Type error");
            System.exit(0);
        }
        return "int";
    }

    /**
     * f0 -> PrimaryExpression()
     * f1 -> "*"
     * f2 -> PrimaryExpression()
     */

    @Override
    public Object visit(TimesExpression n, Object argu) {
        String type1 = (String) n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        String type2 = (String) n.f2.accept(this, argu);
        if (!type1.equals("int") || !type2.equals("int")) {
            //System.out.println("Type Error: Multiplication operands must be of type integer. Found '" + type1
                   // + "' and '" + type2 + "'.");
                   System.out.println("Type error");
            System.exit(0);
        }
        return "int";
    }

    /**
     * f0 -> PrimaryExpression()
     * f1 -> "/"
     * f2 -> PrimaryExpression()
     */

    @Override
    public Object visit(DivExpression n, Object argu) {
        String type1 = (String) n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        String type2 = (String) n.f2.accept(this, argu);
        if (!type1.equals("int") || !type2.equals("int")) {
            //System.out.println("Type Error: Division operands must be of type integer. Found '" + type1 + "' and '"
                   // + type2 + "'.");
                   System.out.println("Type error");
            System.exit(0);
        }
        return "int";
    }

    /**
     * f0 -> PrimaryExpression()
     * f1 -> "["
     * f2 -> PrimaryExpression()
     * f3 -> "]"
     */
    @Override
    public Object visit(ArrayLookup n, Object argu) {
        String arrayType = (String) n.f0.accept(this, argu);
        if(arrayType==null)
        {
            System.out.println("Symbol not found");
            System.exit(0);
        }

        if (!arrayType.equals("int[]")) {
            //System.out.println("Type Error: Array lookup applied on a non-array type '" + arrayType + "'.");
            System.out.println("Type error");
            System.exit(0);
        }
        n.f1.accept(this, argu);
        String indexType = (String) n.f2.accept(this, argu);
        if (!indexType.equals("int")) {
            System.out.println("Type error");
            //System.out.println("Type Error: Array index must be an integer, found '" + indexType + "'.");
            System.exit(0);
        }
        n.f3.accept(this, argu);

        return "int";
    }

    /**
     * f0 -> PrimaryExpression()
     * f1 -> "."
     * f2 -> "length"
     */
    @Override
    public Object visit(ArrayLength n, Object argu) {
        String arrayType = (String) n.f0.accept(this, argu);
        if (!arrayType.equals("int[]")) {
            System.out.println("Type error");
            //System.out.println("Type Error: 'length' property accessed on a non-array type '" + arrayType + "'.");
            System.exit(0);
        }
        return "int";
    }

    /**
     * f0 -> PrimaryExpression() // The object the method is called on (e.g., "new
     * Fac()" or "this")
     * f1 -> "."
     * f2 -> Identifier() // The method name (e.g., "ComputeFac")
     * f3 -> "("
     * f4 -> ( ExpressionList() )? // The arguments passed to the method
     * f5 -> ")"
     */
    @Override
    public Object visit(MessageSend n, Object argu) {

        lst=null;
        //System.out.println("hi");
        String n1=(String)n.f0.accept(this,argu);
       
        n.f1.accept(this,argu);
        String n2=(String)n.f2.f0.toString();
        flag=1;
        n.f2.accept(this,argu);
        flag=0;
        n.f3.accept(this,argu);
        n.f4.accept(this,argu);
        n.f5.accept(this,argu);
        // Start with the initial class name
String currentClassName = n1; 
boolean methodFound = false;
if(this.classes.get(currentClassName)==null)
{
    System.out.println("Type error");
    System.exit(0);
}


// Loop as long as we have a valid class to check (stops when parent is null)
while(currentClassName != null) {
    ClassParameters currentClass = this.classes.get(currentClassName);

    // Check if the method exists in the CURRENT class
    if(currentClass.methods.containsKey(n2)) {
        // Method was found!
        methodFound = true;
        // You can do further checks here if needed.
       // System.out.println("Method '" + n2 + "' found in class '" + currentClassName + "'.");
        // Corrected line
    return this.classes.get(currentClassName).methods.get(n2).returnType;
    } else {
        // If not found, move up to the parent class for the next loop iteration.
        currentClassName = currentClass.parentClassName;
    }
}

// After the loop, check if the method was ever found in the entire hierarchy.
if (!methodFound) {
    System.out.println("Symbol not found");
    System.exit(0);
   // System.out.println("Error: Method '" + n2 + "' not found in class '" + n1 + "' or any of its superclasses.");
}

String[] Arr = lst.split(",");

// You should also check if the number of arguments matches
if (Arr.length != this.classes.get(currentClassName).methods.get(n2).parametersinorder.size()) {
    System.out.println("Type Error");
   // System.out.println("Type Error: Incorrect number of arguments for method '" + n2 + "'.");
    System.exit(0);
}

for (int i = 0; i < Arr.length; i++) {
    String providedArgType = Arr[i];
    // Use .get(i) to access the element from the List
    String expectedParamType = this.classes.get(currentClassName).methods.get(n2).parametersinorder.get(i);

    // Use .equals() to compare the string values
    if (!providedArgType.equals(expectedParamType)) {
        // If they don't match, print a detailed error and exit.
        System.out.println("Type error");
        //System.out.println("Type Error: Incompatible argument type for method '" + n2 + "'.");
        //System.out.println("Argument " + (i + 1) + " expected '" + expectedParamType + "', but found '" + providedArgType + "'.");
        System.exit(0); // Stop the program
    }
}


return null;
    
}
    
       /**
    * f0 -> Expression()
    * f1 -> ( ExpressionRest() )*
    */
    @Override
   public Object visit(ExpressionList n, Object argu) {
    Object _ret=null;
   lst=(String) n.f0.accept(this, argu);
    n.f1.accept(this, argu);

    return _ret;
 }

 /**
  * f0 -> ","
  * f1 -> Expression()
  */
 public Object visit(ExpressionRest n, Object argu) {
    Object _ret=null;
    n.f0.accept(this, argu);
    lst=lst+","+(String)n.f1.accept(this, argu);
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
        Object _ret = n.f0.accept(this, argu);
        return _ret;
    }

    /**
     * f0 -> <INTEGER_LITERAL>
     */
    @Override
    public Object visit(IntegerLiteral n, Object argu) {
        n.f0.accept(this,argu);
        return "int";
    }

    /**
     * f0 -> "true"
     */
    @Override
    public Object visit(TrueLiteral n, Object argu) {
        n.f0.accept(this,argu);
        return "boolean";
    }

    /**
     * f0 -> "false"
     */
    @Override
    public Object visit(FalseLiteral n, Object argu) {
        n.f0.accept(this,argu);
        return "boolean";
    }


    /**
     * f0 -> <IDENTIFIER>
     */

     @Override
     public Object visit(Identifier n, Object argu) {
         String name = n.f0.toString();
 
         // This flag is a special case just to get the method's name as a string
         if (flag == 1) {
             return name;
         }
 
         // Handle contexts where the identifier is a declaration (like a class name)
         if (argu != null && argu.equals("class")) {
             if (this.classes.get(name) == null) {
                System.out.println("Symbol not found");
                System.exit(0);
                 //System.out.println("The class " + name + " is not declared.\n");
             }
             // In this context, we just return the name itself
             return name;
         }
         
         // Handle contexts where the identifier is a method name in a declaration
         if (argu != null && argu.equals("method")) {
              if (this.classes.get(currentClassName).methods.get(name) == null) {
                System.out.println("Symbol not found");
                 //System.out.println("The method " + name + "is not a member of the class " + currentClassName + "\n");
             }
             // Return the name itself
             return name;
         }
 
         // DEFAULT CASE: If it's not a special declaration, the identifier is being used
         // as a variable/value. Look up its type in the symbol table.
         // This now correctly handles both "field" declarations and usages in expressions.
         return getVariableType(name);
     }
       /**
     * f0 -> "this"
     */
    @Override
    public Object visit(ThisExpression n, Object argu) {
        n.f0.accept(this,argu);
        return currentClassName;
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
        n.f0.accept(this,argu);
        n.f1.accept(this,argu);
        n.f2.accept(this,argu);
        String sizeType = (String) n.f3.accept(this, argu);
        if (!sizeType.equals("int")) {
            //System.out.println("Type Error: Array size must be an integer, found '" + sizeType + "'.");
            System.out.println("Type error");
            System.exit(0);
        }
        n.f4.accept(this,argu);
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
        n.f0.accept(this,argu);
        String className = n.f1.f0.toString();
        // System.out.println(className+"\n");
        if (!classes.containsKey(className)) {
            System.out.println("Symbol not found");
            //System.out.println("Type Error: Class '" + className + "' not defined.");
            System.exit(0);
        }
        n.f1.accept(this,argu);
        n.f2.accept(this,argu);
        n.f3.accept(this,argu);
        return className;
    }

     /**
    * f0 -> "!"
    * f1 -> Expression()
    */
    @Override
    public Object visit(NotExpression n, Object argu) {
        // First, get the type of the expression that is being negated.
        // The correct way is to visit it, not to use getVariableType.
        String typeexpr = (String) n.f1.accept(this, argu);
        

        // Now, check if that type is "boolean" using the .equals() method.
        if (!"boolean".equals(typeexpr))
        {
            // The error message is correct, but it was being triggered for the wrong reason.
            //System.out.println("Expression type for '!' must be boolean, but found '" + typeexpr + "'.");
            System.out.println("Type error");
            System.exit(0);
        }
        
        // The result of a ! operation is always a boolean.
        return "boolean";
    }

    /**
     * f0 -> "("
     * f1 -> Expression()
     * f2 -> ")"
     */
    @Override
    public Object visit(BracketExpression n, Object argu) {

        n.f0.accept(this,argu);
         Object _ret=n.f1.accept(this, argu);
         n.f2.accept(this,argu);
         return _ret;

    }
      /**
    * f0 -> "("
    * f1 -> Identifier()
    * f2 -> ")"
    * f3 -> "->"
    * f4 -> Expression()
    */
    
    @Override
    public Object visit(LambdaExpression n, Object argu) {
        // 1. Ensure we are in a valid context (i.e., being assigned to a function type)
        if (lambdapresentsomewhere == null) {
            System.out.println("Type error");
            System.exit(0);
        }

        // 2. Infer the expected parameter and return types from the context string "p#q"
        String[] parts = lambdapresentsomewhere.split("#");
        String expectedParamType = parts[0];
        String expectedReturnType = parts[1];

        // 3. Create a new, temporary scope for the lambda's parameter
        MethodParameters outerMethodScope = this.currentMethod;
        MethodParameters lambdaScope = new MethodParameters("lambda$", "placeholder", 0);
        
        String paramName = n.f1.f0.toString();
        // Add the parameter with its INFERRED type to the new scope
        lambdaScope.addParameter(paramName, expectedParamType);
        
        // Activate the temporary scope
        this.currentMethod = lambdaScope;

        // 4. Now, type-check the lambda's body. The parameter is now in scope.
        String actualReturnType = (String) n.f4.accept(this, argu);

        // 5. Restore the original scope
        this.currentMethod = outerMethodScope;

        // 6. Verify that the body's actual return type matches what we expected
        if (!isSubtype(actualReturnType, expectedReturnType)) {
            System.out.println("Type error");
            System.exit(0);
        }

        // 7. The type of this lambda expression is the contextual type it matches.
        return lambdapresentsomewhere;
    }
 

    
 }




