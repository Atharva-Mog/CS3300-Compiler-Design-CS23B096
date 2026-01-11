package myvisitors;
import java.util.*;

public class ClassParameters {
    public String className;
    public String parentClassName;
    public HashMap<String, String> fields; // field name -> type
    public HashMap<String, MethodParameters> methods; // method name -> MethodParameters

    public ClassParameters(String className, String parentClassName) {
        this.className = className;
        this.parentClassName = parentClassName;
        this.fields = new HashMap<>();
        this.methods = new HashMap<>();
    }
    
    public void addField(String fieldName, String fieldType) {
        fields.put(fieldName, fieldType);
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
