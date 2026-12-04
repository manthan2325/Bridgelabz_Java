/*
 * Problem: Write a Java program to divide pens equally and find the remainder.
 * Run the example and check its output.
 */


import java.util.*;

public class PenDistribution{
    public static void main(String[] args){
        // Use the sample values to show the result.
        int no_of_students = 3;
        int no_of_pens = 14;
        int a = no_of_pens % no_of_students;
        int b = no_of_pens / no_of_students;
        System.out.println("Each student will get " + b + " pens and " + a + " pens will be left over.");
    }
}