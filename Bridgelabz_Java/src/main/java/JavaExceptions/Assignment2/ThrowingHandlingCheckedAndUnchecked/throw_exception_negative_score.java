/*
 * Problem: Throw an exception for a negative score.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.ThrowingHandlingCheckedAndUnchecked;

public class throw_exception_negative_score {
    public static void main(String[] args) {
        // Handle the error so the example can finish.
        int score = -1;
        try { if (score < 0) throw new IllegalArgumentException("Negative score"); } catch (IllegalArgumentException error) { System.out.println(error.getMessage()); }
    }
}
