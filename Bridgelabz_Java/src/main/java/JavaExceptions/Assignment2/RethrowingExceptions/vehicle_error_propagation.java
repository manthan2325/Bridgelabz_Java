/*
 * Problem: Catch an invalid vehicle value in one method and report it to the caller.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.RethrowingExceptions;

public class vehicle_error_propagation {
    static void check(int value) {
        try {
            if (value < 0) throw new IllegalArgumentException("negative value");
        } catch (IllegalArgumentException error) {
            throw new IllegalArgumentException("Vehicle: " + error.getMessage(), error);
        }
    }
    public static void main(String[] args) {
        // The caller handles the error after it is rethrown.
        try { check(-5); }
        catch (IllegalArgumentException error) { System.out.println(error.getMessage()); }
    }
}
