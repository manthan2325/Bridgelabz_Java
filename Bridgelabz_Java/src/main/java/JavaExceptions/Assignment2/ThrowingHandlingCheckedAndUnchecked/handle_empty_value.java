/*
 * Problem: Handle an empty value before using it.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.ThrowingHandlingCheckedAndUnchecked;

public class handle_empty_value {
    public static void main(String[] args) {
        // Handle the error so the example can finish.
        String text = null;
        try { System.out.println(text.length()); } catch (NullPointerException error) { System.out.println("Text is missing"); }
    }
}
