/*
 * Problem: Use the singleton pattern for a simple product example.
 * Run this small example and check the output.
 */
package JavaDesignPatterns.SingleltonDesign;

public class product_singleton_pattern {
    static class Store {
        private static final Store INSTANCE = new Store();
        private Store() { }
        static Store getInstance() { return INSTANCE; }
        void show() { System.out.println("Product store"); }
    }
    public static void main(String[] args) {
        // Both references point to the same instance.
        Store first = Store.getInstance();
        Store second = Store.getInstance();
        first.show();
        System.out.println(first == second);
    }
}
