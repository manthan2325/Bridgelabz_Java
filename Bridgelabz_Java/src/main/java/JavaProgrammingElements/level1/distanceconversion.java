/*
 * Problem: Write a Java program to convert a distance between units.
 * Run the example and check its output.
 */


import java.util.*;

public class distanceconversion{
    public static void main(String[] args){
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        float distance_in_feets = sc.nextInt();
        float distance_in_yard = distance_in_feets / 3;
        float distance_in_miles = distance_in_yard / 1760;  
        System.out.println("Distance in yards: " + distance_in_yard);
        System.out.println("Distance in miles: " + distance_in_miles);
    }
}