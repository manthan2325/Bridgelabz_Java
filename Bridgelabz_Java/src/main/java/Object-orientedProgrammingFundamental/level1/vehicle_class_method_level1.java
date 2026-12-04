/*
 * Problem: Create a vehicle class with a value and a method to show it.
 * Run this small example and check the output.
 */
public class vehicle_class_method_level1 {
    static class Item {
        int count;
        Item(int count) { this.count = count; }
        int totalAfterAdding(int extra) { return count + extra; }
    }
    public static void main(String[] args) {
        // Ask the object to calculate its new total.
        Item item = new Item(6);
        System.out.println("Vehicle: " + item.totalAfterAdding(2));
    }
}
