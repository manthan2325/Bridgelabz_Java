/*
 * Problem: Handle a missing file with a checked exception.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.ExceptionhandlingWithResouceCleanup;

public class handle_missing_file_checked_exception {
    public static void main(String[] args) {
        // Handle the error so the example can finish.
        try { new java.io.FileReader("missing.txt").close(); } catch (java.io.IOException error) { System.out.println("File not found"); }
    }
}
