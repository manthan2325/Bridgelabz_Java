/*
Problem 2 - Java Control Flow Level 1
Write a program to check if the first of three numbers is the smallest.
Hint => 
1. Take three integer inputs a, b, and c from the user.
2. Check if a > b || a > c to determine if a is not the smallest.
3. Print whether a is the smallest or not.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Uses logical OR (||) to check if the first number is greater than either of the other two numbers.

*/
import java.util.*;

public class firstsmallest {
    /*
     * Main method to read three integers and check if the first is the smallest.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        /*
         * If a is greater than b or c, it cannot be the smallest; otherwise it is the smallest.
         */
        if(a > b || a > c){
            System.out.println("a is not the smallest");
        }else{
            System.out.println("a is the smallest");
        }
        sc.close();
    }
}
