/*
 * Problem: Create a course object with a constructor and print its value.
 * Run this small example and check the output.
 */
public class course_constructor {
    static class Item {
        private final String name;
        Item(String name) { this.name = name; }
        String getName() { return name; }
    }
    public static void main(String[] args) {
        // The constructor sets the starting value.
        Item item = new Item("Course");
        System.out.println(item.getName());
    }
}
