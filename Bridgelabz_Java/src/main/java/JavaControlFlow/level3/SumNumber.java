/*
 * Problem: Check whether a number is perfect.
 * Run this small example and check the output.
 */
public class SumNumber {
    public static void main(String[] args) {
        // Use loops and conditions to solve the problem.
        int number = 28, sum = 0;
        for (int divisor = 1; divisor < number; divisor++) {
            if (number % divisor == 0) sum += divisor;
        }
        System.out.println(sum == number);
    }
}
