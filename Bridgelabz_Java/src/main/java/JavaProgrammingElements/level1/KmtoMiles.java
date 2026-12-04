/*
 * Problem: Write a Java program to convert kilometers to miles.
 * Run the example and check its output.
 */


import java.util.*;

public class KmtoMiles{
    public static void main(String[] args){
        // Use the sample values to show the result.
        System.out.println("Enter the kilometer");
        double km = 10.8;
        double miles = 1.6 * km;
        System.out.println("The distance  " + km + " km in miles is " + miles + "\n");
    }
}