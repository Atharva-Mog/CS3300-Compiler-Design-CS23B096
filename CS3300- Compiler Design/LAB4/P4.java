import java.text.ParseException;

import myvisitor.Firstpass;
import syntaxtree.*;
import visitor.*;

public class P4 {
   public static void main(String [] args) {
      try {
         Node root = new MiniIRParser(System.in).Goal();
         // System.out.println("Program parsed successfully1");
    //       GJNoArguDepthFirst <String> v= new GJNoArguDepthFirst<>();

            Firstpass v = new Firstpass();
            root.accept(v, null);
      
      }
      catch (Exception e) {
         System.out.println(e.toString());
      }
   }

    

}