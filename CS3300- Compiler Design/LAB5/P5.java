import java.util.Map;

import myvisitor.*;
import myvisitor.BuildCFG.Metadata_procedure;
import myvisitor.Madhav.procData;
// import myvisitor.Madhav.procData; // This is commented out, which is fine
import syntaxtree.*;
import visitor.*;

public class P5 {
   public static void main(String[] args) {
      try {
         Node root = new microIRParser(System.in).Goal();
        // System.out.println("Program parsed successfully");
         
         // Madhav x=new Madhav();
         // root.accept(x,null);
         // for (Map.Entry<String, procData> entry : x.allProcedures.entrySet()) {
         //      procData proc = entry.getValue(); // get the procData object
         //      x.calculateInOut((proc));
         //      x.SuccessorResolver(proc);
         //       }
         //       x.printStmtInfo();
         
         BuildCFG x = new BuildCFG();
         root.accept(x, null);
         
         for (Map.Entry<String, Metadata_procedure> entry : x.procmap.entrySet()) {
            Metadata_procedure proc = entry.getValue(); // get the procData object
            x.Successors(proc);
         }
         
         for (Map.Entry<String, Metadata_procedure> entry : x.procmap.entrySet()) {
            Metadata_procedure proc = entry.getValue(); // get the procData object
            x.inout(proc);
         }
         
         //x.printStmtInfo();
         

        // System.out.println("\n--- Starting Register Allocation ---\n");

         // 2. This is the loop you were asking for:
         //    Loop through each procedure in x.procmap
         for (Map.Entry<String, Metadata_procedure> entry : x.procmap.entrySet()) {

            // Get the current procedure
            Metadata_procedure proc = entry.getValue();
            Linearscan l= new Linearscan(proc);
             //System.out.println(proc.procedure_name);
            

           // System.out.println("===== Allocating for Procedure: " + proc.procedure_name + " =====");

            // 3. Call the Linearscan methods *for this procedure*

            // This clears and populates l.mapping for 'proc'
            l.liveness_anal(proc);

            // This runs the allocation, using l.mappingsssss
            l.runLinearScan(proc);
            l.resolvestack(proc);

            // This prints the results from l.mapping
            //l.printAllocation();

            //System.out.println("========================================\n");

            //x.printstmtlist();

         } // <-- MISSING BRACE for the for-loop
         Printer y=new Printer(x.procmap);
         root.accept(y, null);


      } // <-- MISSING BRACE for the try-block
      catch (ParseException e) {
         System.out.println(e.toString());
      }
   } // <-- MISSING BRACE for the main-method
} // <-- MISSING BRACE for the Main-class