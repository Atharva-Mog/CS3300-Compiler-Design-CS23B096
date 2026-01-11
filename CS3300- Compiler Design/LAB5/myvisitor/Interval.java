package myvisitor;

public class Interval {
    
        String varName; // The variable this interval represents
        int start;
        int end;

        // Allocation results
        String assignedRegister = null; // e.g., "s0"
        int stackOffset = -1; // e.g., 0, 4, 8 (offset from frame pointer)
                              // -1 means not spilled

        // Constructor
        Interval(String name, int start, int end) {
            this.varName = name;
            this.start = start;
            this.end = end;
        }

        // For debugging
        @Override
        public String toString() {
            String result = (assignedRegister != null)
                    ? assignedRegister
                    // This now prints STACK[0], STACK[1], etc.
                    : "STACK[" + stackOffset + "]";
            return "Interval " + varName + " [" + start + ", " + end + "] -> " + result;
        }
    }

