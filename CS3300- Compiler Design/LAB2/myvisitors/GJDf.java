package myvisitors;

import syntaxtree.*;
import visitor.GJDepthFirst;
import java.util.*;

public class GJDf extends GJDepthFirst<Object, Object> {
    // Symbol table: className -> ClassParameters
    public Map<String, ClassParameters> classes = new HashMap<>();

    public GJDf(Map<String, ClassParameters> classes) {
        this.classes = classes;
        ClassParameters integerClass = new ClassParameters("Integer", null);
        ClassParameters booleanClass = new ClassParameters("Boolean", null);

        classes.put("Integer", integerClass);
        classes.put("Boolean", booleanClass);

    }

    public ClassParameters currentClass = null;
    public MethodParameters currentMethod = null;

    // To keep track of scope depth
    // private int scopeDepth = 0;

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

        String mainClassName = n.f1.f0.toString();
        currentClass = new ClassParameters(mainClassName, null);
        classes.put(mainClassName, currentClass);

        // Create a MethodParameters object for main
        currentMethod = new MethodParameters("main", "void", 1);

        String paramName = n.f11.f0.toString();
        currentMethod.addParameter(paramName, "String[]");

        // Add the main method to the current class
        currentClass.addMethod(currentMethod);

        // System.out.println("MainClass: " + mainClassName);
        // System.out.println("Main method with param: " + paramName);

        // Visit body
        n.f14.accept(this, argu);

        // Reset after finishing
        currentMethod = null;
        currentClass = null;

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
        n.f1.accept(this, argu);
        String className = n.f1.f0.toString();
        currentClass = new ClassParameters(className, null);
        classes.put(className, currentClass);
        // System.out.println("Class: " + className);
        n.f2.accept(this, argu);
        n.f3.accept(this, argu);
        n.f4.accept(this, argu);
        n.f5.accept(this, argu);

        currentClass = null; // Reset after finishing the class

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
        n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        String className = n.f1.f0.toString();

        n.f2.accept(this, argu);
        n.f3.accept(this, argu);
        String parentClassName = n.f3.f0.toString();
        currentClass = new ClassParameters(className, parentClassName);
        classes.put(className, currentClass);
        // System.out.println("Class: " + className + " extends " + parentClassName);
        n.f4.accept(this, argu);
        n.f5.accept(this, argu);
        n.f6.accept(this, argu);
        n.f7.accept(this, argu);
        currentClass = null; // Reset after finishing the class
        return _ret;
    }

    /**
     * f0 -> Type()
     * f1 -> Identifier()
     * f2 -> ";"
     */
    @Override
    public Object visit(VarDeclaration n, Object argu) {
        Object _ret = null;
        n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        // String varType = n.f0.f0.toString();
        String varType = (String) n.f0.accept(this, argu);
        String varName = n.f1.f0.toString();
        if (currentMethod != null) {
            currentMethod.addLocalVar(varName, varType);
            // System.out.println(" LocalVar: " + varName + " of type " + varType + " in
            // method " + currentMethod.methodName);
        } else if (currentClass != null) {
            currentClass.addField(varName, varType);
            // System.out.println(" Field: " + varName + " of type " + varType + " in class
            // " + currentClass.className);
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
     */
    @Override
    public Object visit(MethodDeclaration n, Object argu) {
        Object _ret = null;
        n.f0.accept(this, argu);

        // Correctly visit the Type node (n.f1) and get the string result.
        String returnType = (String) n.f1.accept(this, argu); // Correct

        n.f2.accept(this, argu);
        String methodName = n.f2.f0.toString();
        currentMethod = new MethodParameters(methodName, returnType, 1);
        if (currentClass != null) {
            currentClass.addMethod(currentMethod);
        }

        // Visit the rest of the method body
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

        currentMethod = null;

        return _ret;
    }

    /**
     * f0 -> Type()
     * f1 -> Identifier()
     */
    @Override
    public Object visit(FormalParameter n, Object argu) {
        Object _ret = null;
        n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        String paramType = (String) n.f0.accept(this, argu);
        String paramName = n.f1.f0.toString();
        if (currentMethod != null) {
            currentMethod.addParameter(paramName, paramType);
            // System.out.println(" Parameter: " + paramName + " of type " + paramType + "
            // in method " + currentMethod.methodName);
        }
        if (currentClass != null) {
            // System.out.println(" Parameter: " + paramName + " of type " + paramType + "
            // in method " + currentMethod.methodName + " of class " +
            // currentClass.className);
        }
        return _ret;
    }

    /**
     * f0 -> <IDENTIFIER>
     */
    @Override
    public Object visit(Identifier n, Object argu) {
        return n.f0.toString();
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
        // Object _ret=null;
        return n.f0.accept(this, argu);
    }

    /**
     * f0 -> "int"
     * f1 -> "["
     * f2 -> "]"
     */
    @Override
    public Object visit(ArrayType n, Object argu) {
        // Object _ret=null;
        n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        n.f2.accept(this, argu);
        String type = "int[]";
        // if (currentMethod != null) {
        // System.out.println(" Type: " + type + " in method " +
        // currentMethod.methodName);
        // } else if (currentClass != null) {
        // System.out.println(" Type: " + type + " in class " + currentClass
        // .className);
        // }
        // if(currentClass != null) {
        // System.out.println(" Type: " + type + " in class " + currentClass
        // .className);
        // }

        return type;
    }

    /**
     * f0 -> "boolean"
     */
    @Override
    public Object visit(BooleanType n, Object argu) {
        // Object _ret=null;
        n.f0.accept(this, argu);
        String type = "boolean";
        // if (currentMethod != null) {
        // System.out.println(" Type: " + type + " in method " +
        // currentMethod.methodName);
        // } else if (currentClass != null) {
        // System.out.println(" Type: " + type + " in class " + currentClass.className);
        // }
        // if(currentClass != null) {
        // System.out.println(" Type: " + type + " in class " + currentClass
        // .className);
        // }
        return type;
    }

    /**
     * f0 -> "int"
     */
    @Override
    public Object visit(IntegerType n, Object argu) {
        // Object _ret=null;
        n.f0.accept(this, argu);
        String type = "int";
        // if (currentMethod != null) {
        // System.out.println(" Type: " + type + " in method " +
        // currentMethod.methodName);
        // } else if (currentClass != null) {
        // System.out.println(" Type: " + type + " in class " + currentClass.className);
        // }
        // if(currentClass != null) {
        // System.out.println(" Type: " + type + " in class " + currentClass
        // .className);
        // }

        return type;
    }

    /**
     * f0 -> "Function"
     * f1 -> "<"
     * f2 -> Identifier()
     * f3 -> ","
     * f4 -> Identifier()
     * f5 -> ">"
     */
    @Override
    public Object visit(LambdaType n, Object argu) {
        Object _ret = null;
        n.f0.accept(this, argu);

        n.f1.accept(this, argu);
        n.f2.accept(this, argu);
        String t1 = n.f2.f0.toString();
        n.f3.accept(this, argu);
        n.f4.accept(this, argu);
        String t2 = n.f4.f0.toString();
        n.f5.accept(this, argu);
        _ret = t1 + "#" + t2;
        return _ret;
    }

    public void printSymbolTable() {
        System.out.println("\n================ SYMBOL TABLE ================\n");
        for (String className : classes.keySet()) {
            ClassParameters cls = classes.get(className);
            System.out.printf("Class: %-15s", cls.className);
            if (cls.parentClassName != null) {
                System.out.printf("  extends %-15s", cls.parentClassName);
            }
            System.out.println("\n------------------------------------------------");

            // Print class fields
            if (!cls.fields.isEmpty()) {
                System.out.println("  Fields:");
                System.out.printf("    %-15s | %-15s\n", "Name", "Type");
                System.out.println("    -------------------------------");
                for (String fieldName : cls.fields.keySet()) {
                    System.out.printf("    %-15s | %-15s\n", fieldName, cls.fields.get(fieldName));
                }
                System.out.println();
            }

            // Print methods
            if (!cls.methods.isEmpty()) {
                System.out.println("  Methods:");
                for (String methodName : cls.methods.keySet()) {
                    MethodParameters m = cls.methods.get(methodName);
                    System.out.printf("    Method: %-15s | Return: %-10s\n", methodName, m.returnType);

                    // Parameters
                    if (!m.parameters.isEmpty()) {
                        System.out.println("      Parameters:");
                        System.out.printf("        %-15s | %-15s\n", "Name", "Type");
                        System.out.println("        -------------------------------");
                        for (String pName : m.parameters.keySet()) {
                            System.out.printf("        %-15s | %-15s\n", pName, m.parameters.get(pName));
                        }
                    }

                    // Local Variables
                    if (!m.localVars.isEmpty()) {
                        System.out.println("      Local Variables:");
                        System.out.printf("        %-15s | %-15s\n", "Name", "Type");
                        System.out.println("        -------------------------------");
                        for (String vName : m.localVars.keySet()) {
                            System.out.printf("        %-15s | %-15s\n", vName, m.localVars.get(vName));
                        }
                    }
                    System.out.println(); // Blank line after each method
                }
            }

            System.out.println(); // Blank line after each class
        }
        System.out.println("==============================================\n");
    }

}
