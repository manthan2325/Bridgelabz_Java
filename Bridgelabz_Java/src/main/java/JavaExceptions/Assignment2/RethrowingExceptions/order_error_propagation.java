/*
 * Problem: Catch an invalid order value in one method and report it to the caller.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.RethrowingExceptions;

public class order_error_propagation {
    static void check(int value) {
        try {
            if (value < 0) throw new IllegalArgumentException("negative value");
        } catch (IllegalArgumentException error) {
            throw new IllegalArgumentException("Order: " + error.getMessage(), error);
        }
    }
    public static void main(String[] args) {
        // The caller handles the error after it is rethrown.
        try { check(-3); }
        catch (IllegalArgumentException error) { System.out.println(error.getMessage()); }
    }
}
