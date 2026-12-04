/*
 * Problem: Catch a number error and rethrow it as a different exception for score.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment3.RethrowingExceptionswithDifferentTypes;

public class score_number_error_rethrow {
    static int parse(String text) {
        try { return Integer.parseInt(text); }
        catch (NumberFormatException error) {
            throw new IllegalArgumentException("Invalid score input", error);
        }
    }
    public static void main(String[] args) {
        // The caller receives a different exception type.
        try { System.out.println(parse("wrong")); }
        catch (IllegalArgumentException error) { System.out.println(error.getMessage()); }
    }
}
