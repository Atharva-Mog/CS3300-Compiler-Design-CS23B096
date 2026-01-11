import syntaxtree.*;
import visitor.*;
import myvisitor.*;
import java.util.*;

public class Main {
   public static void main(String [] args) {
      try {
         Node root = new MiniJavaParser(System.in).Goal();
         //System.out.println("Program parsed successfully");
         
         LinkedHashMap <String, ClassParameters> classes = new LinkedHashMap<>();
         LinkedHashMap <String, Vector <String>> g_h=new LinkedHashMap<>();
         Symboltable visitor = new Symboltable(classes,g_h);   // create the visitor
         root.accept(visitor, null);  // traverse the AST
         //visitor.propagateInheritance();
            //visitor.offsetter();
         
         Vector <String> order=visitor.topoSort(visitor.Graph_hierarchy);
         visitor.propagateInheritance(order);
         visitor.setoffset();
          //visitor.printSymbolTable();  // print the symbol table
         // visitor.printAllWhereThisMethodCameFrom();
        // System.out.println("Symbol table printed successfully.\n");

         
         IRGenerator visitor2=new IRGenerator(classes);
         root.accept(visitor2,null);
         System.out.println(visitor2.getIR());

      //   IRgen2 visitor2=new IRgen2(classes);
      //    root.accept(visitor2,null);
      //    System.out.println(visitor2.ir.toString());  

        

         
      }
      catch (ParseException e) {
         System.out.println(e.toString());
      }
   }
}