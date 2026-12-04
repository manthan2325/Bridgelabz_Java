/*
 * Problem: Print all prime numbers up to 30.
 * Run this small example and check the output.
 */
public class divisor {
    public static void main(String[] args) {
        // Use loops and conditions to solve the problem.
        for (int number = 2; number <= 30; number++) {
            boolean prime = true;
            for (int divisor = 2; divisor < number; divisor++) {
                if (number % divisor == 0) prime = false;
            }
            if (prime) System.out.println(number);
        }
    }
}
