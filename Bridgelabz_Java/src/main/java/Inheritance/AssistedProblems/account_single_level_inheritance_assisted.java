/*
 * Problem: Show single-level inheritance with a account example.
 * Run this small example and check the output.
 */
public class account_single_level_inheritance_assisted {
    static class Parent { void show() { System.out.println("Account parent"); } }
    static class Child extends Parent { void child() { System.out.println("child"); } }
    public static void main(String[] args) {
        // A child object can use its own and its parent's methods.
        Child item = new Child();
        item.show(); item.child();
    }
}
