/*
 * Problem: Write a Java program to calculate a result from income.
 * Run the example and check its output.
 */


import java.util.*;

public class income{
    public static void main(String[] args){
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int salary = sc.nextInt();
        int bonus = sc.nextInt();
        int total_income = salary + bonus;
        System.out.println("The salary is INR " + salary + " and bonus is INR " + bonus + ". Hence Total Income is INR " + total_income + "\n");
    }
}