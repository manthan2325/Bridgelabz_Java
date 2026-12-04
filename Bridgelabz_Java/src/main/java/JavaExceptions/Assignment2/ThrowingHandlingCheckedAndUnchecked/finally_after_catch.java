/*
 * Problem: Show that a finally block runs after a catch.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.ThrowingHandlingCheckedAndUnchecked;

public class finally_after_catch {
    public static void main(String[] args) {
        // Handle the error so the example can finish.
        try { Integer.parseInt("bad"); } catch (NumberFormatException error) { System.out.println("Invalid input"); } finally { System.out.println("Finished"); }
    }
}
