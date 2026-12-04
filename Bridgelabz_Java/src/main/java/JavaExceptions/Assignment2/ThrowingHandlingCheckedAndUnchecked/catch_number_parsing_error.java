/*
 * Problem: Catch a number parsing error.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.ThrowingHandlingCheckedAndUnchecked;

public class catch_number_parsing_error {
    public static void main(String[] args) {
        // Handle the error so the example can finish.
        try { System.out.println(Integer.parseInt("abc")); } catch (NumberFormatException error) { System.out.println("Not a number"); }
    }
}
