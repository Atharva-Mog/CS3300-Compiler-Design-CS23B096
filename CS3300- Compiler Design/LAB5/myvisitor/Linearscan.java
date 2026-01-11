package myvisitor;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;

import myvisitor.BuildCFG;
import myvisitor.BuildCFG.Metadata_procedure;
import myvisitor.BuildCFG.Metadata_statement;

public class Linearscan {

    // resolvingstack, resolving all the spilled arguments here

    public void resolvestack(Metadata_procedure x) {
        HashMap<String, Integer> st = x.stackdata;
        int counter = 0;
        if (x.funcargs > 4) {
            for (int i = 4; i < x.funcargs; i++) {
                st.put("TEMP" + i, +(i - 4));
                counter++;
            }
        }
        for (Map.Entry<String, Interval> entry : mapping.entrySet()) {
            String var = entry.getKey();
            Interval interval = entry.getValue();
            if (interval.assignedRegister == null) {
                if (!st.containsKey(var)) {
                    st.put(var, counter);
                    counter++;
                }
            }
        }
        for (int i = 0; i < 8; i++) // callee saved
        {
            st.put("s" + i, counter);
            counter++;
        }
        for (int i = 0; i < 10; i++) // caller saved
        {
            st.put("t" + i, counter);
            counter++;
        }

    }

    public HashMap<String, Interval> mapping = new HashMap<>(); // register mapping

    public Metadata_procedure infofirstparse;

    List<String> registers = Arrays.asList(
            "s0", "s1", "s2", "s3", "s4", "s5", "s6", "s7", // Callee-saved
            "t0", "t1", "t2", "t3", "t4", "t5", "t6", "t7", "t8", "t9" // Caller-saved
    );

    public List<Interval> active = new ArrayList<>();
    public Stack<String> freeRegisters = new Stack<>();
    public int stackOffsetCounter = 0;

    public int numArgsOnStack = 0;

    public Linearscan(Metadata_procedure input) {
        infofirstparse = input;
        mapping = input.register_map;
    }

    public void liveness_anal(Metadata_procedure x) {
        mapping.clear(); // Clear mapping for this new procedure
        List<Metadata_statement> statements = x.contents_statements;
        int numStatements = statements.size();

        // 1. Get all unique TEMPs defined or used in this procedure
        HashSet<String> allTemps = new HashSet<>();
        for (Metadata_statement stmt : statements) {
            allTemps.addAll(stmt.def);
            allTemps.addAll(stmt.use);
        }

        // 2. Initialize intervals for all TEMPs with an "invalid" range
        for (String var : allTemps) {
            // We will find the real min(start) and max(end)
            // (start = max_int, end = -1)
            mapping.put(var, new Interval(var, numStatements + 1, -1)); 
        }
        
        // 3. Iterate through all statements to find the true first and last line
        //    where each TEMP is live.
        for (int i = 0; i < numStatements; i++) {
            Metadata_statement stmt = statements.get(i);
            
            // A variable is live AT this line if it's in the 'in' set
            // (live on entry) or if it's defined here (live from this point).
            HashSet<String> liveNow = new HashSet<>(stmt.in);
            liveNow.addAll(stmt.def);

            for (String var : liveNow) {
                // Check if this is a TEMP we are tracking
                if (mapping.containsKey(var)) { 
                    Interval iv = mapping.get(var);
                    
                    // Update the start of the interval
                    if (i < iv.start) {
                        iv.start = i; // Found an earlier start line
                    }
                    
                    // Update the end of the interval
                    if (i > iv.end) {
                        iv.end = i; // Found a later end line
                    }
                }
            }
        }
    }

    public void runLinearScan(Metadata_procedure proc) {
        // sorting intervals by start point 
        List<Interval> intervals = new ArrayList<>(mapping.values());
        intervals.sort(Comparator.comparingInt(iv -> iv.start));

        // Initializing register pool and active list
        freeRegisters.clear();
        freeRegisters.addAll(registers);
        active.clear();

        this.numArgsOnStack = Math.max(0, proc.funcargs - 4);
        stackOffsetCounter = this.numArgsOnStack;

        for (Interval i : intervals) {
            expireOldIntervals(i);

            if (active.size() == registers.size()) {
                spillAtInterval(i);
            } else {
                i.assignedRegister = freeRegisters.pop();
                addIntervalToActive(i);
            }
        }
    }

    public void expireOldIntervals(Interval i) {
        Iterator<Interval> it = active.iterator();
        while (it.hasNext()) {
            Interval j = it.next();
            if (j.end >= i.start) {
                return;
            }
            it.remove();
            freeRegisters.push(j.assignedRegister);
        }
    }

    public void spillAtInterval(Interval i) {
        Interval spill = active.get(active.size() - 1);

        if (spill.end > i.end) {
            i.assignedRegister = spill.assignedRegister;
            spill.assignedRegister = null;
            spill.stackOffset = getNewStackOffset(); 
            active.remove(active.size() - 1);
            addIntervalToActive(i);
        } else {
            i.assignedRegister = null;
           
        }
    }



    private void addIntervalToActive(Interval i) {
        int pos = 0;
        while (pos < active.size() && active.get(pos).end < i.end) {
            pos++;
        }
        active.add(pos, i);
    }


    private int getNewStackOffset() {
        int offset = stackOffsetCounter;
        stackOffsetCounter++; 
        return offset;
    }


    //printing helper function
    public void printAllocation() {
        System.out.println("--- Register Allocation Results ---");

        ArrayList<Interval> intervals = new ArrayList<>(mapping.values());
        intervals.sort(Comparator.comparing(iv -> iv.varName));

        for (Interval iv : intervals) {
           // System.out.println(iv.varName + "--> " + iv.stackOffset);
          //  System.out.println(iv.varName + "-->"+ iv.assignedRegister);
            System.out.println(iv.start +" "+ iv.end+ " "+iv.assignedRegister + " " + iv.varName);
        }
        // for (Map.Entry<String, Integer> entry : infofirstparse.stackdata.entrySet()) {
        //     // You can print the key, the value, or both
        //     System.out.println(entry.getKey() + ": " + entry.getValue());
        // }



        int newlySpilledSlots = stackOffsetCounter - this.numArgsOnStack;

        // System.out.println("--- End of Allocation ---");
        // System.out.println("Stack slots for arguments (5+): " + this.numArgsOnStack);
        // System.out.println("Stack slots for local spills: " + newlySpilledSlots);
        // System.out.println("Total stack slots needed: " + stackOffsetCounter);
    }
}