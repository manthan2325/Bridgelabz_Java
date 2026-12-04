/*
 * Problem: Use the adapter pattern for a simple student example.
 * Run this small example and check the output.
 */
package JavaDesignPatterns.AdapterPattern;

public class student_adapter_pattern {
    interface Target { void run(); }
    static class OldTool { void oldRun() { System.out.println("Old Student tool"); } }
    static class Adapter implements Target {
        private final OldTool oldTool;
        Adapter(OldTool oldTool) { this.oldTool = oldTool; }
        public void run() { oldTool.oldRun(); }
    }
    public static void main(String[] args) {
        // The adapter lets the new interface use the old tool.
        Target target = new Adapter(new OldTool());
        target.run();
    }
}
