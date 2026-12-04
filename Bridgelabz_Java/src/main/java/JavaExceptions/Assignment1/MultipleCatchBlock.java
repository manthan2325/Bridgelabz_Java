/*
 * Problem: Demonstrate how Multiple Catch Block can be handled with Java exceptions.
 * Run the example and check its output.
 */

package JavaExceptions.Assignment1;


public class MultipleCatchBlock {
    public static void main(String[] args) {
        // Handle the error and show what happened.
        int[] arr = {10, 20, 30, 40};
        int index = 2;

        try {
            System.out.println("Value at index " + index + ": " + arr[index]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index!");

        } catch (NullPointerException e) {
            System.out.println("Array is not initialized!");
        }
    }
}