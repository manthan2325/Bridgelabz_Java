/*
 * Problem: Wrap a parsing error with a clearer vehicle message.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment3.ExceptionWrappingandUnwrapping;

public class vehicle_parsing_error_message {
    static int parse(String text) {
        try { return Integer.parseInt(text); }
        catch (NumberFormatException error) {
            throw new IllegalArgumentException("Bad vehicle number", error);
        }
    }
    public static void main(String[] args) {
        // The new exception keeps the original cause.
        try { System.out.println(parse("bad")); }
        catch (IllegalArgumentException error) { System.out.println(error.getCause().getClass().getSimpleName()); }
    }
}
