import syntaxtree.*;
import visitor.*;
import myvisitor.*;

public class P6 {
    public static void main(String[] args) {
        try {
            MiniRAParser parser = new MiniRAParser(System.in);
            Node root = parser.Goal(); // or whatever your start rule is
            root.accept(new myfinalparse(),null); 
        } catch (ParseException e) {
            System.out.println(e.toString());
        }
    }
}
