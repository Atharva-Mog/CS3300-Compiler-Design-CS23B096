import syntaxtree.*;
import visitor.*;
import myvisitors.*;
import java.util.*;

public class Main {
   public static void main(String [] args) {
      try {
         Node root = new MiniJavaParser(System.in).Goal();
         //System.out.println("Program parsed successfully");
         
         Map <String, ClassParameters> classes = new HashMap<>();
         GJDf visitor = new GJDf(classes);   // create the visitor
         root.accept(visitor, null);  // traverse the AST
         // visitor.printSymbolTable();  // print the symbol table
        // System.out.println("Symbol table printed successfully.\n");

         typechecker3 typevisitor = new typechecker3(classes);
         //typevisitor.printSymbolTable();
         root.accept(typevisitor, null);
         System.out.println("Program type checked successfully");
        // System.out.println("Second parse done successfully.\n");

        

         
      }
      catch (ParseException e) {
         System.out.println(e.toString());
      }
   }
}
