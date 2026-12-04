/*
 * Problem: Handle two different errors in nested try blocks for a student example.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment3.ExceptionHandlinginNestedTryBlocks;

public class student_nested_try_catch {
    public static void main(String[] args) {
        // Handle the inner error before the outer block finishes.
        try {
            try { System.out.println(Integer.parseInt("bad")); }
            catch (NumberFormatException error) { System.out.println("not a number"); }
            int[] values = {1, 2};
            System.out.println(values[4]);
        } catch (ArrayIndexOutOfBoundsException error) {
            System.out.println("index not found for student");
        }
    }
}
