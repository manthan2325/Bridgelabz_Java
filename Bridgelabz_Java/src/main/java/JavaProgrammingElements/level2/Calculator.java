/*
 * Problem: Write a Java program to perform arithmetic operations.
 * Run the example and check its output.
 */


import java.util.*;

public class Calculator{
    public static void main(String[] args){
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int op1 = (a + b) * c;
        int op2 =  a * (b + c);
        int op3 = c + (a / b);
        int op4 = (a % b) + c;
        System.out.println("The results of Int Operations are " + op1 + ", " + op2 + ", and " + op3 + ", " + op4 + "\n");
    }
}
