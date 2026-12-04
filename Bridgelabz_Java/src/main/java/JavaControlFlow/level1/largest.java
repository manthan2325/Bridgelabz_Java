/*
Problem 3 - Java Control Flow Level 1
Write a program to check which of three numbers is the largest.
Hint => 
1. Take three integer inputs a, b, and c from the user.
2. Use if-else if-else with logical AND (&&) to compare a against b and c, and b against a and c.
3. Print which variable holds the largest value.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Compares three numbers using an if-else if-else ladder with logical AND (&&) conditions.

*/
import java.util.*;

public class largest {
    /*
     * Main method to read three integers and print the largest one.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        /*
         * Determine the largest among a, b, and c using pairwise comparisons.
         */
        if(a > b && a > c){
            System.out.println("a is the largest");
        }else if(b > a && b > c){
            System.out.println("b is the largest");
        }else{
            System.out.println("c is the largest");
        }
        sc.close();
    }
}
