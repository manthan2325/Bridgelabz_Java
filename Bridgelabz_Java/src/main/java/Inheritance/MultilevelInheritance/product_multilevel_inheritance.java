/*
 * Problem: Show multilevel inheritance with a product example.
 * Run this small example and check the output.
 */
public class product_multilevel_inheritance {
    static class Parent { void show() { System.out.println("Product parent"); } }
    static class Child extends Parent { void child() { System.out.println("child"); } }
    static class Grandchild extends Child { void grandchild() { System.out.println("grandchild"); } }
    public static void main(String[] args) {
        // The last class inherits methods from both earlier levels.
        Grandchild item = new Grandchild();
        item.show(); item.child(); item.grandchild();
    }
}
