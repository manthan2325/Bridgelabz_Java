/*
 * Problem: Use the facade pattern for a simple order example.
 * Run this small example and check the output.
 */
package JavaDesignPatterns.FacadePattern;

public class order_facade_pattern {
    static class FirstStep { void run() { System.out.println("Prepare Order"); } }
    static class SecondStep { void run() { System.out.println("Finish Order"); } }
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
