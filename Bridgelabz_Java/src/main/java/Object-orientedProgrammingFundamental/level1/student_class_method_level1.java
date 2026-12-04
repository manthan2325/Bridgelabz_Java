/*
 * Problem: Create a student class with a value and a method to show it.
 * Run this small example and check the output.
 */
public class student_class_method_level1 {
    static class Item {
        int count;
        Item(int count) { this.count = count; }
        int totalAfterAdding(int extra) { return count + extra; }
    }
    public static void main(String[] args) {
        // Ask the object to calculate its new total.
        Item item = new Item(2);
        System.out.println("Student: " + item.totalAfterAdding(2));
    }
}
