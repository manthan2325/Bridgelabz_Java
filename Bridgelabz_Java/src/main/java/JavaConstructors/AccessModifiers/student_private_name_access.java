/*
 * Problem: Keep a student name private and read it through a public method.
 * Run this small example and check the output.
 */
public class student_private_name_access {
    static class Item {
        private String name;
        Item(String name) { this.name = name; }
        public String getName() { return name; }
    }
    public static void main(String[] args) {
        // Read the private field through its method.
        Item item = new Item("Student");
        System.out.println(item.getName());
    }
}
