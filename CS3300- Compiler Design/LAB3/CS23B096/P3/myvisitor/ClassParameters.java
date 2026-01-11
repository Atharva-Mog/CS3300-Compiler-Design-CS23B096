package myvisitor;
import java.util.*;

class Fieldinfo
{
    String type;
    int offset;

    public Fieldinfo(String type, int offset) {
        this.type = type;
        this.offset = offset;
    }
    public Fieldinfo(Fieldinfo other) {
        this.type = other.type; 
        this.offset = other.offset;
    }
    
    
}
public class ClassParameters {
    public String className;
    public String parentClassName;
    public LinkedHashMap<String, Fieldinfo> fields; // field name -> type,offset 
    public LinkedHashMap<String, MethodParameters> methods; // method name -> MethodParameters
    public LinkedHashMap <String,Fieldinfo> finalfields;
    public LinkedHashMap <String, MethodParameters> finalmethods;
    public LinkedHashMap<String,String> wherethismethodcamefrom;

    public ClassParameters(String className, String parentClassName) {
        this.className = className;
        this.parentClassName = parentClassName;
        this.fields = new LinkedHashMap<>();
        this.methods = new LinkedHashMap<>();
        this.finalfields=new LinkedHashMap<>();
        this.finalmethods=new LinkedHashMap<>();
    }
    
    public void addField(String fieldName, Fieldinfo fi) {
        fields.put(fieldName, fi);
    }

    
    public void addMethod(MethodParameters method) {
        methods.put(method.methodName, method);
    }


    @Override
    public String toString() {
        return "Class: " + className +
               ", Parent: " + parentClassName +
               ", Fields: " + fields +
               ", Methods: " + methods.values();
    }
}
