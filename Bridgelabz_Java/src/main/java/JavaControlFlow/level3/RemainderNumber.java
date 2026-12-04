/*
 * Problem: Find the sum of digits of an integer.
 * Run this small example and check the output.
 */
public class RemainderNumber {
    public static void main(String[] args) {
        // Use loops and conditions to solve the problem.
        int number = 483, sum = 0;
        while (number > 0) { sum += number % 10; number /= 10; }
        System.out.println(sum);
    }
}
