/*
 * Problem: Use an interface to describe an action for a book.
 * Run this small example and check the output.
 */
public class book_interface_action {
    interface Action { void show(); }
    static class Item implements Action {
        public void show() { System.out.println("Book is ready"); }
    }
    public static void main(String[] args) {
        // Call the implementation through the interface type.
        Action action = new Item();
        action.show();
    }
}
