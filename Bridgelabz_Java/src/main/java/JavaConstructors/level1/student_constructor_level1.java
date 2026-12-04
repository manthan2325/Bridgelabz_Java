/*
 * Problem: Create a student object with a constructor and print its value.
 * Run this small example and check the output.
 */
public class student_constructor_level1 {
    static class Item {
        private final String name;
        Item(String name) { this.name = name; }
        String getName() { return name; }
    }
    public static void main(String[] args) {
        // The constructor sets the starting value.
        Item item = new Item("Student");
        System.out.println(item.getName());
    }
}
