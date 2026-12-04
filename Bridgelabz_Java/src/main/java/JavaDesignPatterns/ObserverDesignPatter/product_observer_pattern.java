/*
 * Problem: Use the observer pattern for a simple product example.
 * Run this small example and check the output.
 */
package JavaDesignPatterns.ObserverDesignPatter;

public class product_observer_pattern {
    interface Listener { void update(String value); }
    static class Subject {
        private final java.util.List<Listener> listeners = new java.util.ArrayList<>();
        void add(Listener listener) { listeners.add(listener); }
        void notifyAllListeners(String value) {
            for (Listener listener : listeners) listener.update(value);
        }
    }
    public static void main(String[] args) {
        // Both listeners receive the same update.
        Subject subject = new Subject();
        subject.add(value -> System.out.println("First: " + value));
        subject.add(value -> System.out.println("Second: " + value));
        subject.notifyAllListeners("Product changed");
    }
}
