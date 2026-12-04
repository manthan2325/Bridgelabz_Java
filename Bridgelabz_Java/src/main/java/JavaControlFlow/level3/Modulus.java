/*
 * Problem: Find the greatest common divisor of two numbers.
 * Run this small example and check the output.
 */
public class Modulus {
    public static void main(String[] args) {
        // Use loops and conditions to solve the problem.
        int a = 24, b = 18;
        while (b != 0) { int remainder = a % b; a = b; b = remainder; }
        System.out.println(a);
    }
}
