/*
 * Problem: Model a course that contains another object and print both details.
 * Run this small example and check the output.
 */
public class course_object_relation {
    static class Detail {
        String name;
        Detail(String name) { this.name = name; }
    }
    static class Item {
        Detail detail;
        Item(Detail detail) { this.detail = detail; }
        void show() { System.out.println("Course uses " + detail.name); }
    }
    public static void main(String[] args) {
        // Pass one object to another to show their relationship.
        Detail detail = new Detail("sample detail");
        new Item(detail).show();
    }
}
