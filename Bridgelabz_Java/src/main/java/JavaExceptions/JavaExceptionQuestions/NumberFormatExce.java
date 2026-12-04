/*
 * Problem: Demonstrate how Number Format Exce can be handled with Java exceptions.
 * Run the example and check its output.
 */

package JavaExceptions.JavaExceptionQuestions;
public class NumberFormatExce {
    public static void main(String[] args) {
        // Handle the error and show what happened.
        String input = "Asher";

        try {
            int divisor = Integer.parseInt(input);
            int result = 100 / divisor;

            System.out.println(result);
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid integer.");
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        }

        System.out.println("End of program.");
    }
}