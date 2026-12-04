/*
 * Problem: Create a vehicle object with a constructor and print its value.
 * Run this small example and check the output.
 */
public class vehicle_constructor {
    static class Item {
        private final String name;
        Item(String name) { this.name = name; }
        String getName() { return name; }
    }
    public static void main(String[] args) {
        // The constructor sets the starting value.
        Item item = new Item("Vehicle");
        System.out.println(item.getName());
    }
}
