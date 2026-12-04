/*
 * Problem: Show hybrid inheritance with a ticket example.
 * Run this small example and check the output.
 */
public class ticket_hybrid_inheritance {
    interface Printable { void print(); }
    static class Parent { void show() { System.out.println("Ticket parent"); } }
    static class Child extends Parent implements Printable {
        public void print() { System.out.println("printed child"); }
    }
    public static void main(String[] args) {
        // Java combines class inheritance with an interface here.
        Child item = new Child();
        item.show(); item.print();
    }
}
