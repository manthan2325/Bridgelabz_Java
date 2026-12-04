/*
Problem 16 - Java Control Flow Level 1
Write a program to print whether each number from 1 to n is odd or even.
Hint => 
1. Take an integer input n from the user.
2. Loop i from 1 to n using a for loop.
3. Check if i % 2 == 0 to print whether i is an even number or an odd number.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Iterates from 1 to n with a for loop and uses the modulo operator (%) to classify each integer as even or odd.

*/
import java.util.*;

public class OddorEven {
    /*
     * Main method to iterate from 1 to n and print whether each number is even or odd.
     */
    public static void main(String[] args){
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        /*
         * Check parity of each integer from 1 to n.
         */
        for(int i=1;i<=n;i++){
            if(i % 2 == 0){
                System.out.println("Even Number:" + i);
            }else{
                System.out.println("Odd Number" + i);
            }
        }
        sc.close();
    }
}
