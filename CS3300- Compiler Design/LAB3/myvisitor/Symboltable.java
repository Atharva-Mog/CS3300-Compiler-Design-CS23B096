package myvisitor;

import syntaxtree.*;
import visitor.GJDepthFirst;
import java.util.*;

public class Symboltable extends GJDepthFirst<Object, Object> {
    // Symbol table: className -> ClassParameters
    public LinkedHashMap<String, ClassParameters> symboltable = new LinkedHashMap<>();
    public LinkedHashMap <String, Vector <String>> Graph_hierarchy=new LinkedHashMap<>();

    public Symboltable(LinkedHashMap<String, ClassParameters> symboltable, LinkedHashMap <String, Vector <String>> gr) {
        this.symboltable = symboltable;
        this.Graph_hierarchy=gr;
        ClassParameters integerClass = new ClassParameters("Integer", null);
        ClassParameters booleanClass = new ClassParameters("Boolean", null);

        symboltable.put("Integer", integerClass);
        symboltable.put("Boolean", booleanClass);

    }

    public ClassParameters currentClass = null;
    public MethodParameters currentMethod = null;
   // public int offset=0;
    public int scope=0;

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
        n.f0.accept(this,argu);
        n.f1.accept(this,argu);

        String mainClassName = n.f1.f0.toString();
        currentClass = new ClassParameters(mainClassName, null);
        symboltable.put(mainClassName, currentClass);
        Graph_hierarchy.put(mainClassName, new Vector<>());

        // Create a MethodParameters object for main
        currentMethod = new MethodParameters("main", "void", 1);

        String paramName = n.f11.f0.toString();
        currentMethod.addParameter(paramName, "String[]");

        // Add the main method to the current class
        currentClass.addMethod(currentMethod);

        // System.out.println("MainClass: " + mainClassName);
        // System.out.println("Main method with param: " + paramName);
        n.f3.accept(this,argu);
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
        n.f14.accept(this, argu);
        n.f15.accept(this,argu);
        n.f16.accept(this,argu);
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
        symboltable.put(className, currentClass);
        Graph_hierarchy.put(className, new Vector<>());
        // System.out.println("Class: " + className);
        n.f2.accept(this, argu);
        n.f3.accept(this, argu);
        n.f4.accept(this, argu);
        n.f5.accept(this, argu);

        currentClass = null; 
        //offset=0;  //ensuring that offset is set to 0   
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
        Graph_hierarchy.get(parentClassName).add(className);
        
        currentClass = new ClassParameters(className, parentClassName);
        symboltable.put(className, currentClass);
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
            Fieldinfo v = new Fieldinfo(varType,0);
            currentClass.addField(varName,v);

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
        scope=0;
        n.f0.accept(this, argu);

        // Correctly visit the Type node (n.f1) and get the string result.
        String returnType = (String) n.f1.accept(this,argu);
//n.f1.accept(this,argu);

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


   /**
    * f0 -> "{"
    * f1 -> ( Statement() )*
    * f2 -> "}"
    */
   public Object visit(Block n, Object argu) {
    
    scope++;
    n.f0.accept(this,argu);
    n.f1.accept(this,argu);
    n.f2.accept(this,argu);
    scope--;
    return null;
    
 }

public static Vector<String> topoSort(Map <String, Vector <String>> Graph_hierarchy) {
    // Step 1: Compute indegree of each node
    Map<String, Integer> indegree = new HashMap<>();
    for (String node : Graph_hierarchy.keySet()) {
        indegree.putIfAbsent(node, 0); // ensure every parent exists
        for (String child : Graph_hierarchy.get(node)) {
            indegree.put(child, indegree.getOrDefault(child, 0) + 1);
        }
    }

    // Step 2: Collect all nodes with indegree 0
    Queue<String> q = new LinkedList<>();
    for (Map.Entry<String, Integer> e : indegree.entrySet()) {
        if (e.getValue() == 0) {
            q.add(e.getKey());
        }
    }

    // Step 3: Standard Kahn’s algorithm
    Vector<String> order = new Vector<>();
    while (!q.isEmpty()) {
        String node = q.poll();
        order.add(node);

        if (Graph_hierarchy.containsKey(node)) {
            for (String child : Graph_hierarchy.get(node)) {
                indegree.put(child, indegree.get(child) - 1);
                if (indegree.get(child) == 0) {
                    q.add(child);
                }
            }
        }
    }

    return order;
}

public void propagateInheritance(Vector<String> order) {
    if (order == null) return; // nothing to do

    for (String className : order) {
        if (className == null) continue; // skip null entries

        ClassParameters cls = symboltable.get(className);
        if (cls == null) continue; // skip if class not found in symboltable

        // --- Step 1: Handle the parent's members ---
        if (cls.parentClassName != null) {
            ClassParameters parent = symboltable.get(cls.parentClassName);
            if (parent != null) {
                if (parent.wherethismethodcamefrom != null) {
                    if (cls.wherethismethodcamefrom == null) {
                        cls.wherethismethodcamefrom = new LinkedHashMap<>();
                    }
                    cls.wherethismethodcamefrom.putAll(parent.wherethismethodcamefrom);
                }
                if (parent.finalfields != null) {
                    if (cls.finalfields == null) {
                        cls.finalfields = new LinkedHashMap<>();
                    }
                    cls.finalfields.putAll(parent.finalfields);
                }
                if (parent.finalmethods != null) {
                    if (cls.finalmethods == null) {
                        cls.finalmethods = new LinkedHashMap<>();
                    }
                    cls.finalmethods.putAll(parent.finalmethods);
                }
            }
        }

        // --- Step 2: Handle the current class's members ---
        if (cls.fields != null) {
            if (cls.finalfields == null) {
                cls.finalfields = new LinkedHashMap<>();
            }
            cls.finalfields.putAll(cls.fields);
        }

        if (cls.methods != null) {
            if (cls.wherethismethodcamefrom == null) {
                cls.wherethismethodcamefrom = new LinkedHashMap<>();
            }
            for (Map.Entry<String, MethodParameters> elem : cls.methods.entrySet()) {
                String methodName = elem.getKey();
                if (methodName != null) {
                    cls.wherethismethodcamefrom.put(methodName, className);
                }
            }

            if (cls.finalmethods == null) {
                cls.finalmethods = new LinkedHashMap<>();
            }
            cls.finalmethods.putAll(cls.methods);
        }
    }
}



public void setoffset() {
    for (Map.Entry<String, ClassParameters> entry : symboltable.entrySet()) {
        String className = entry.getKey();
        ClassParameters cls = entry.getValue();

        LinkedHashMap<String, Fieldinfo> lm = cls.finalfields;
        LinkedHashMap <String,MethodParameters> ll=cls.finalmethods;
        int counter1 = 0;
        int counter2 = 0;

        for (Map.Entry<String, Fieldinfo> fieldEntry : lm.entrySet()) {
            String fieldName = fieldEntry.getKey();
            Fieldinfo fieldInfo = fieldEntry.getValue();

            fieldInfo.offset=counter1;

            // Example: update offset using counters
            //fieldInfo.offset = counter1;  // or counter2 depending on logic
            counter1 ++;  // increment as needed, e.g., 4 bytes for int
            //++;     // another counter if needed

            // Debug print
            //System.out.println("Class: " + className + ", Field: " + fieldName + ", Offset: " + fieldInfo.offset);
        }
        for(Map.Entry <String, MethodParameters> fielEntry:ll.entrySet())
        {
            String methodName = fielEntry.getKey();
            MethodParameters mp = fielEntry.getValue();
            mp.offset=counter2;
            counter2 ++;  
            
        }
    }
}


//     public void propagateInheritance() {
//         for (ClassParameters cls : symboltable.values()) {
//             inheritFromParent(cls);
//         }
//     }

//     private void inheritFromParent(ClassParameters cls) {
//         if (cls.parentClassName == null) return;

//         ClassParameters parent = symboltable.get(cls.parentClassName);
//         if (parent == null) {
//             System.err.println("Warning: parent class " + cls.parentClassName + " not found for " + cls.className);
//             return;
//         }

//         // Recursively inherit from ancestors first
//         inheritFromParent(parent);

//        // Inherit fields if not overridden
// for (Map.Entry<String, Fieldinfo> entry : parent.fields.entrySet()) {
//     if (!cls.fields.containsKey(entry.getKey())) {
//         cls.fields.put(entry.getKey(), new Fieldinfo(entry.getValue())); // deep copy
//     }
// }

// // Inherit methods if not overridden
// for (Map.Entry<String, MethodParameters> entry : parent.methods.entrySet()) {
//     if (!cls.methods.containsKey(entry.getKey())) {
//         cls.methods.put(entry.getKey(), new MethodParameters(entry.getValue())); // deep copy
//     }
// }

//     }

//     public void offsetter() {
//         for (ClassParameters cls : symboltable.values()) {
//             ClassParameters parent = null;
//             if (cls.parentClassName != null) {
//                 parent = symboltable.get(cls.parentClassName);
//             }
//             cls.setOffsets(parent);
//         }
//     }
    
    

    public void printSymbolTable() {
        System.out.println("\n================ SYMBOL TABLE ================\n");
        for (String className : symboltable.keySet()) {
            ClassParameters cls = symboltable.get(className);
            System.out.printf("Class: %-15s", cls.className);
            if (cls.parentClassName != null) {
                System.out.printf("  extends %-15s", cls.parentClassName);
            }
            System.out.println("\n------------------------------------------------");
    
            // Print class fields
            if (!cls.finalfields.isEmpty()) {
                System.out.println("  Fields:");
                // UPDATED HEADER
                System.out.printf("    %-15s | %-15s | %-10s\n", "Name", "Type", "Offset");
                System.out.println("    ------------------------------------------");
    
                for (String fieldName : cls.finalfields.keySet()) {
                    Fieldinfo info = cls.finalfields.get(fieldName);
                    System.out.printf("    %-15s | %-15s | %-10d\n", fieldName, info.type, info.offset);
                }
                System.out.println();
            }
    
            // Print methods
            if (!cls.finalmethods.isEmpty()) {
                System.out.println("  Methods:");
                System.out.printf("    %-15s | %-10s | %-10s\n", "Method", "Return", "Offset");
                System.out.println("    ------------------------------------------");
    
                for (String methodName : cls.finalmethods.keySet()) {
                    MethodParameters m = cls.finalmethods.get(methodName);
                    System.out.printf("    %-15s | %-10s | %-10d\n", methodName, m.returnType, m.offset);
    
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
                    if (!m.fields.isEmpty()) {
                        System.out.println("      Local Variables:");
                        System.out.printf("        %-15s | %-15s\n", "Name", "Type");
                        System.out.println("        -------------------------------");
                        for (String vName : m.fields.keySet()) {
                            System.out.printf("        %-15s | %-15s\n", vName, m.fields.get(vName));
                        }
                    }
                    System.out.println();
                }
            }
    
            System.out.println();
        }
        System.out.println("==============================================\n");
    }

    public void printAllWhereThisMethodCameFrom() {
        if (symboltable == null || symboltable.isEmpty()) {
            System.out.println("Symbol table is empty.");
            return;
        }
    
        for (Map.Entry<String, ClassParameters> entry : symboltable.entrySet()) {
            String className = entry.getKey();
            ClassParameters cls = entry.getValue();
    
            System.out.println("=== Class: " + className + " ===");
    
            if (cls == null || cls.wherethismethodcamefrom == null || cls.wherethismethodcamefrom.isEmpty()) {
                System.out.println("  No methods recorded.");
            } else {
                for (Map.Entry<String, String> methodEntry : cls.wherethismethodcamefrom.entrySet()) {
                    String methodName = methodEntry.getKey();
                    String originClass = methodEntry.getValue();
                    System.out.println("  " + methodName + "  <-- defined in " + originClass);
                }
            }
    
            System.out.println(); // blank line between classes
        }
    }
    


}