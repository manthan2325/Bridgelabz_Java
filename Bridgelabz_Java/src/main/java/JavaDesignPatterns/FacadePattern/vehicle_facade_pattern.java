/*
 * Problem: Use the facade pattern for a simple vehicle example.
 * Run this small example and check the output.
 */
package JavaDesignPatterns.FacadePattern;

public class vehicle_facade_pattern {
    static class FirstStep { void run() { System.out.println("Prepare Vehicle"); } }
    static class SecondStep { void run() { System.out.println("Finish Vehicle"); } }
    static class Facade {
        private final FirstStep first = new FirstStep();
        private final SecondStep second = new SecondStep();
        void complete() { first.run(); second.run(); }
    }
    public static void main(String[] args) {
        // One facade method runs both smaller steps.
        new Facade().complete();
    }
}
