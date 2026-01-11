package myvisitors;
import java.util.*;

public class MethodParameters {
    public String methodName;
    public String returnType;
    public int level; // scope depth for this method
    public HashMap<String, String> parameters; // paramName -> type
    public ArrayList <String> parametersinorder;
    public HashMap<String, String> localVars;  // localVarName -> type

    public MethodParameters(String methodName, String returnType, int level) {
        this.methodName = methodName;
        this.returnType = returnType;
        this.level = level;
        this.parameters = new HashMap<>();
        this.localVars = new HashMap<>();
        this.parametersinorder=new ArrayList <>();
    }

    public void addParameter(String name, String type) {
        parameters.put(name, type);
        parametersinorder.add(type);
    }

    public void addLocalVar(String name, String type) {
        localVars.put(name, type);

    }

    @Override
    public String toString() {
        return "Method: " + methodName +
               ", ReturnType: " + returnType +
               ", Level: " + level +
               ", Parameters: " + parameters +
               ", Locals: " + localVars;
    }
}
