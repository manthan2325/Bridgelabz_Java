/*
 * Problem: Show hierarchical inheritance with a account example.
 * Run this small example and check the output.
 */
public class account_hierarchical_inheritance {
    static class Parent { void show() { System.out.println("Account parent"); } }
    static class First extends Parent { void first() { System.out.println("first child"); } }
    static class Second extends Parent { void second() { System.out.println("second child"); } }
    public static void main(String[] args) {
        // Both children can use the parent's method.
        First a = new First(); Second b = new Second();
        a.show(); a.first(); b.show(); b.second();
    }
}
