/*
 * Problem: Demonstrate this, static, final, and instanceof with a student object.
 * Run this small example and check the output.
 */
public class student_java_keywords {
    static class Item {
        static int created = 0;
        final String name;
        Item(String name) { this.name = name; created++; }
    }
    public static void main(String[] args) {
        // This field belongs to each object, while the count is shared.
        Object item = new Item("Student");
        if (item instanceof Item found) System.out.println(found.name);
        System.out.println(Item.created);
    }
}
