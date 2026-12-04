/*
 * Problem: Use the factory method pattern for a simple ticket example.
 * Run this small example and check the output.
 */
package JavaDesignPatterns.FactorymethordPatter;

public class ticket_factory_method_pattern {
    interface Product { void show(); }
    abstract static class Creator {
        abstract Product create();
        void run() { create().show(); }
    }
    static class SimpleCreator extends Creator {
        Product create() { return () -> System.out.println("Ticket product"); }
    }
    public static void main(String[] args) {
        // The creator decides which product to make.
        Creator creator = new SimpleCreator();
        creator.run();
    }
}
