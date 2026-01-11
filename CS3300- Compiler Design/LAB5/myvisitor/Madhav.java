package myvisitor;

import syntaxtree.*;
import visitor.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Vector;

public class Madhav extends GJDepthFirst <Object, Object> {
    public static class procData {
        public String name;
        public Vector<StmtInfo> stmtList = new Vector<>();
        public HashMap<String, StmtInfo> stmtMap = new HashMap<>();
        public StmtInfo lastStmt = null;
        public HashMap<String, String> regMap;
        public Vector<String> spilledRegs = new Vector<>();
        public HashMap<String, String> spilledRegsMap = new HashMap<>(); // for convenience
        public int numArgs;
        public int stackSlots = 8; // callee saved regs = 8
        public int maxArgsInCall = 0;
        public boolean hasCall = false;
    }

    public static class StmtInfo {
        public String label;
        public HashSet<String> use = new HashSet<>();
        public HashSet<String> def = new HashSet<>();
        public HashSet<String> in = new HashSet<>();
        public HashSet<String> out = new HashSet<>();
        public Vector<StmtInfo> successors = new Vector<>();
        public Vector<String> successorLabels = new Vector<>();
        public Stmt stmtNode;
        public Integer lineNo;
    }

    public HashMap<String, procData> allProcedures = new HashMap<>();
    private procData currentProc = null;
    Integer linecount = 1;
    boolean hasCalled = false;

    public void SuccessorResolver(procData proc) {
        for (StmtInfo stmt : proc.stmtList) {
            for (String label : stmt.successorLabels) {
                StmtInfo succ = proc.stmtMap.get(label);
                if (succ != null) {
                    stmt.successors.add(succ);
                }
            }
        }
    }

    public void calculateInOut(procData proc) {
        boolean changed = false;

        do {
            changed = false;
            for (int i = proc.stmtList.size() - 1; i >= 0; i--) {
                StmtInfo st = proc.stmtList.get(i);
                HashSet<String> In_ = new HashSet<>(st.in);
                HashSet<String> Out_ = new HashSet<>(st.out);
                st.out.clear();
                for (StmtInfo succ : st.successors) {
                    st.out.addAll(succ.in);
                }

                st.in.clear();
                st.in.addAll(st.use);
                for (String s : st.out) {
                    if (!st.def.contains(s)) {
                        st.in.add(s);
                    }
                }

                if (!st.in.equals(In_) || !st.out.equals(Out_)) {
                    changed = true;
                }
            }
        } while (changed);
    }

    public void printStmtInfo() {
    int i = 1; // use int for simplicity

    for (Map.Entry<String, procData> entry : allProcedures.entrySet()) {
        procData proc = entry.getValue(); // get the procData object

        System.out.println("Procedure name : " + proc.name);

        for (StmtInfo stmt : proc.stmtList) {
            System.out.println("stmt number " + i++);
            System.out.println("Use: ");
            for (String useTemp : stmt.use) {
                System.out.print(useTemp + " ");
            }

            System.out.println("\nDef: ");
            for (String defTemp : stmt.def) {
                System.out.print(defTemp + " ");
            }

            System.out.println("\nSuccessors: ");
            for (StmtInfo succ : stmt.successors) {
                System.out.print(succ.lineNo + " ");
            }

            System.out.println("\nIn: ");
            for (String si : stmt.in) {
                System.out.print(si + " ");
            }

            System.out.println("\nOut: ");
            for (String so : stmt.out) {
                System.out.print(so + " ");
            }

            System.out.println("\n-------------------------------------");
        }
    }
}

    
    /**
     * f0 -> "MAIN"
     * f1 -> StmtList()
     * f2 -> "END"
     * f3 -> ( Procedure() )*
     * f4 -> <EOF>
     */
    public Object visit(Goal n, Object argu) {
        Object _ret = null;
        hasCalled = false;
        currentProc = new procData();
        currentProc.name = "MAIN";
        n.f0.accept(this, argu);
        StmtInfo firstStmt = (StmtInfo) n.f1.accept(this, argu);
        if(hasCalled){
            currentProc.stackSlots += 10;
        }
        currentProc.stmtMap.put(n.f0.toString(), firstStmt);
        allProcedures.put(currentProc.name, currentProc);
        currentProc = null;
        n.f2.accept(this, argu);
        n.f3.accept(this, argu);
        n.f4.accept(this, argu);
        return _ret;
    }

    /**
     * f0 -> ( ( Label() )? Stmt() )*
     */
    public Object visit(StmtList n, Object argu) {
        StmtInfo firstStmt = null;
        Integer i = 0;
        for (Node node : n.f0.nodes) {
            NodeSequence both = (NodeSequence) node;
            NodeOptional optionalLabel = (NodeOptional) both.elementAt(0);

            StmtInfo currentStmt = new StmtInfo();
            currentStmt.lineNo = linecount++;
            currentProc.stmtList.add(currentStmt);

            if (currentProc.lastStmt != null && !(currentProc.lastStmt.stmtNode.f0.choice instanceof JumpStmt))
                currentProc.lastStmt.successors.add(currentStmt);

            if (optionalLabel.present()) {
                String label = (String) optionalLabel.node.accept(this, argu);
                currentStmt.label = label;
                currentProc.stmtMap.put(label, currentStmt);
            }
            both.elementAt(1).accept(this, currentStmt);
            currentStmt.stmtNode = (Stmt) both.elementAt(1);
            currentProc.lastStmt = currentStmt;
            if (firstStmt == null)
                firstStmt = currentStmt;
        }
        return firstStmt;
    }

    /**
     * f0 -> Label()
     * f1 -> "["
     * f2 -> IntegerLiteral()
     * f3 -> "]"
     * f4 -> StmtExp()
     */
    public Object visit(Procedure n, Object argu) {
        Object _ret = null;
        linecount = 1;
        currentProc = new procData();
        currentProc.name = n.f0.f0.toString();
        currentProc.numArgs = Integer.valueOf(n.f2.f0.toString());
        currentProc.stackSlots += Math.max(0, currentProc.numArgs - 4);
        hasCalled = false;
        n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        n.f2.accept(this, argu);
        n.f3.accept(this, argu);
        StmtInfo firstStmt = (StmtInfo) n.f4.accept(this, argu);
        currentProc.stmtMap.put(n.f0.f0.toString(), firstStmt);
        if (hasCalled) {
            currentProc.stackSlots += 10;
        }
        allProcedures.put(currentProc.name, currentProc);
        currentProc = null;
        return _ret;
    }

    /**
     * f0 -> "BEGIN"
     * f1 -> StmtList()
     * f2 -> "RETURN"
     * f3 -> SimpleExp()
     * f4 -> "END"
     */
    public Object visit(StmtExp n, Object argu) {
        n.f0.accept(this, argu);
        StmtInfo firstStmt = (StmtInfo) n.f1.accept(this, argu);
        n.f2.accept(this, argu);
        Vector<String> vars = (Vector<String>)n.f3.accept(this, argu);
        if (vars.size()>0) {
            String usedTemp = vars.firstElement();
            StmtInfo currentStmt = currentProc.lastStmt;
            currentStmt.use.add(usedTemp);
        }
        n.f4.accept(this, argu);
        currentProc.lastStmt = null;
        return firstStmt;
    }

    /**
     * f0 -> "CJUMP"
     * f1 -> Temp()
     * f2 -> Label()
     */
    public Object visit(CJumpStmt n, Object argu) {
        Object _ret = null;
        StmtInfo currentStmt = (StmtInfo) argu;
        n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        String label = (String) n.f2.accept(this, argu);
        String usedTemp = (String) n.f1.accept(this, argu);
        currentStmt.use.add(usedTemp);
        currentStmt.successorLabels.add(label);
        return _ret;
    }

    /**
     * f0 -> "JUMP"
     * f1 -> Label()
     */
    public Object visit(JumpStmt n, Object argu) {
        Object _ret = null;
        StmtInfo currentStmt = (StmtInfo) argu;
        n.f0.accept(this, argu);
        String label = (String) n.f1.accept(this, argu);
        currentStmt.successorLabels.add(label);
        return _ret;
    }

    /**
     * f0 -> "HSTORE"
     * f1 -> Temp()
     * f2 -> IntegerLiteral()
     * f3 -> Temp()
     */
    public Object visit(HStoreStmt n, Object argu) {
        Object _ret = null;
        StmtInfo currentStmt = (StmtInfo) argu;
        n.f0.accept(this, argu);
        String usedTemp = (String) n.f1.accept(this, argu);
        n.f2.accept(this, argu);
        currentStmt.use.add(usedTemp);
        usedTemp = (String) n.f3.accept(this, argu);
        currentStmt.use.add(usedTemp);
        return _ret;
    }

    /**
     * f0 -> "HLOAD"
     * f1 -> Temp()
     * f2 -> Temp()
     * f3 -> IntegerLiteral()
     */
    public Object visit(HLoadStmt n, Object argu) {
        Object _ret = null;
        StmtInfo currentStmt = (StmtInfo) argu;
        n.f0.accept(this, argu);
        String usedTemp = (String) n.f1.accept(this, argu);
        currentStmt.def.add(usedTemp);
        usedTemp = (String) n.f2.accept(this, argu);
        currentStmt.use.add(usedTemp);
        n.f3.accept(this, argu);
        return _ret;
    }

    /**
     * f0 -> "MOVE"
     * f1 -> Temp()
     * f2 -> Exp()
     */
    public Object visit(MoveStmt n, Object argu) {
        Object _ret = null;
        StmtInfo currentStmt = (StmtInfo) argu;
        n.f0.accept(this, argu);
        String usedTemp = (String) n.f1.accept(this, argu);
        currentStmt.def.add(usedTemp);
        Vector<String> temps = (Vector<String>) n.f2.accept(this, argu);
        currentStmt.use.addAll(temps);
        return _ret;
    }

    /**
     * f0 -> "PRINT"
     * f1 -> SimpleExp()
     */
    public Object visit(PrintStmt n, Object argu) {
        Object _ret = null;
        StmtInfo currentStmt = (StmtInfo) argu;
        n.f0.accept(this, argu);
        Vector<String> tempsUsed = (Vector<String>) n.f1.accept(this, argu);
        for (String temp : tempsUsed) {
            currentStmt.use.add(temp);
        }
        return _ret;
    }

    

    /**
     * f0 -> Call()
     * | HAllocate()
     * | BinOp()
     * | SimpleExp()
     */
    public Object visit(Exp n, Object argu) {
        Object _ret = null;
        Vector<String> tempsUsed = (Vector<String>) n.f0.accept(this, argu);
        return tempsUsed;
    }

    /**
     * f0 -> "CALL"
     * f1 -> SimpleExp()
     * f2 -> "("
     * f3 -> ( Temp() )*
     * f4 -> ")"
     */
    public Object visit(Call n, Object argu) {
        Object _ret = null;
        hasCalled = true;
        Vector<String> tempsUsed = new Vector<>();
        n.f0.accept(this, argu);
        Vector<String> vars = (Vector<String>) n.f1.accept(this, argu);
        if (vars.size()>0)
            tempsUsed.add(vars.firstElement());
        currentProc.maxArgsInCall = Math.max(currentProc.maxArgsInCall, n.f3.nodes.size());
        currentProc.hasCall = true;
        for (Node node : n.f3.nodes) {
            String usedTemp = (String) node.accept(this, argu);
            tempsUsed.add(usedTemp);
        }

        n.f4.accept(this, argu);
        return tempsUsed;
    }

    /**
     * f0 -> "HALLOCATE"
     * f1 -> SimpleExp()
     */
    public Object visit(HAllocate n, Object argu) {
        Vector<String> tempsUsed = new Vector<>();
        n.f0.accept(this, argu);
        String temp = ((Vector<String>) n.f1.accept(this, argu)).firstElement();
        if (temp != null)
            tempsUsed.add(temp);
        return tempsUsed;
    }

    /**
     * f0 -> Operator()
     * f1 -> Temp()
     * f2 -> SimpleExp()
     */
    public Object visit(BinOp n, Object argu) {
        Object _ret = null;
        Vector<String> tempsUsed = new Vector<>();
        n.f0.accept(this, argu);
        String temp = (String) n.f1.accept(this, argu);
        tempsUsed.add(temp);
        temp = ((Vector<String>) n.f2.accept(this, argu)).firstElement();
        if (temp != null)
            tempsUsed.add(temp);
        return tempsUsed;
    }

    /**
     * f0 -> Temp()
     * | IntegerLiteral()
     * | Label()
     */
    public Object visit(SimpleExp n, Object argu) {
        String temp = null;
        Vector<String> tempsUsed = new Vector<>();
        temp = (String) n.f0.accept(this, argu);
        if (temp != null && n.f0.choice instanceof Temp) {
            tempsUsed.add(temp);
        }
        return tempsUsed;
    }

    /**
     * f0 -> "TEMP"
     * f1 -> IntegerLiteral()
     */
    public Object visit(Temp n, Object argu) {
        Object _ret = null;
        n.f0.accept(this, argu);
        n.f1.accept(this, argu);
        return "TEMP" + n.f1.f0.toString();
    }

    /**
     * f0 -> <IDENTIFIER>
     */
    public Object visit(Label n, Object argu) {
        Object _ret = null;
        n.f0.accept(this, argu);
        return n.f0.toString();
    }

}

	