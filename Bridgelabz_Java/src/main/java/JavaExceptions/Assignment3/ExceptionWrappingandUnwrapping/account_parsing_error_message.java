/*
 * Problem: Wrap a parsing error with a clearer account message.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment3.ExceptionWrappingandUnwrapping;

public class account_parsing_error_message {
    static int parse(String text) {
        try { return Integer.parseInt(text); }
        catch (NumberFormatException error) {
            throw new IllegalArgumentException("Bad account number", error);
        }
    }
    public static void main(String[] args) {
        // The new exception keeps the original cause.
        try { System.out.println(parse("bad")); }
        catch (IllegalArgumentException error) { System.out.println(error.getCause().getClass().getSimpleName()); }
    }
}
