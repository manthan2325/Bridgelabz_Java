/*
 * Problem: Use the abstract factory pattern for a simple course example.
 * Run this small example and check the output.
 */
package JavaDesignPatterns.AbstractFactory;

public class course_abstract_factory_pattern {
    interface Button { void show(); }
    interface LabelView { void show(); }
    interface Factory { Button button(); LabelView label(); }
    static class BasicFactory implements Factory {
        public Button button() { return () -> System.out.println("Course button"); }
        public LabelView label() { return () -> System.out.println("Course label"); }
    }
    public static void main(String[] args) {
        // One factory supplies a matching pair of objects.
        Factory factory = new BasicFactory();
        factory.button().show();
        factory.label().show();
    }
}
