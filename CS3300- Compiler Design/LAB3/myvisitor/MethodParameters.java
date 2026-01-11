package myvisitor;
import java.util.*;

public class MethodParameters {
    public String methodName;
    public String returnType;
    public int level; // scope depth for this method
    public LinkedHashMap<String, String> parameters; // paramName -> type
    public ArrayList <String> parametersinorder;
    public  LinkedHashMap<String, String> fields;  // localVarName -> type
    public int offset;

    public MethodParameters(String methodName, String returnType, int level) {
        this.methodName = methodName;
        this.returnType = returnType;
        this.level = level;
        this.parameters = new LinkedHashMap<>();
        this.fields = new LinkedHashMap<>();
        this.parametersinorder=new ArrayList <>();
    }
   
    
    public MethodParameters(MethodParameters other) {
        this.methodName = other.methodName;
        this.returnType = other.returnType;
        this.level = other.level;
        this.offset = other.offset;
        this.parameters = new LinkedHashMap<>(other.parameters);
        this.parametersinorder = new ArrayList<>(other.parametersinorder);
        this.fields = new LinkedHashMap<>(other.fields);
    }
    

    public void addParameter(String name, String type) {
        parameters.put(name, type);
        parametersinorder.add(type);
    }

    public void addLocalVar(String name, String type) {
        fields.put(name, type);

    }

    @Override
    public String toString() {
        return "Method: " + methodName +
               ", ReturnType: " + returnType +
               ", Level: " + level +
               ", Parameters: " + parameters +
               ", Fields: " + fields;
    }
}
