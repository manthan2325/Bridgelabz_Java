/*
 * Problem: Write a Java program to work with a distance in kilometers.
 * Run the example and check its output.
 */


import java.util.*;

public class Kilometer{
    public static void main(String[] args){
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        double km = sc.nextInt();
        double miles = 1.6 * km;
        System.out.println("The total miles is " + miles + " mile for the given " + km + " km");
    }
}