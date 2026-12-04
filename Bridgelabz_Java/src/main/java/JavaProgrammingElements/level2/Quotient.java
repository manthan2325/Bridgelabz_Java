/*
 * Problem: Write a Java program to find a quotient and remainder.
 * Run the example and check its output.
 */

import java.util.*;

public class Quotient{
    public static void main(String[] args){
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int quotient = a / b;
        int remainder = a % b;
        System.out.println("The quotient and remainder of " + a + " and " + b + " is " + quotient + " and " + remainder + "\n");
    }
}