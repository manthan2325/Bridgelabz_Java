/*
 * Problem: Catch an invalid array position.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.ThrowingHandlingCheckedAndUnchecked;

public class catch_invalid_array_position {
    public static void main(String[] args) {
        // Handle the error so the example can finish.
        try { System.out.println(new int[]{1, 2}[4]); } catch (ArrayIndexOutOfBoundsException error) { System.out.println("Index missing"); }
    }
}
