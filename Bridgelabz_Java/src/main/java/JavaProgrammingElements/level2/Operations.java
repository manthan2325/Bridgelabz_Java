/*
 * Problem: Write a Java program to show different arithmetic operations.
 * Run the example and check its output.
 */


import java.util.*;

public class Operations{
    public static void main(String[] args){
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        double op1 = (a + b) * c;
        double op2 =  a * (b + c);
        double op3 = c + (a / b);
        double op4 = (a % b) + c;
        System.out.println("The results of Double Operations are " + op1 + ", " + op2 + ", and " + op3 + ", " + op4 + "\n");
    }
}
