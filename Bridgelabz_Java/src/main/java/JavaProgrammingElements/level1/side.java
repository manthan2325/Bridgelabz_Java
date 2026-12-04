/*
 * Problem: Write a Java program to use a side length to calculate a shape measurement.
 * Run the example and check its output.
 */


import java.util.Scanner;

public class side{
    public static void main(String[] args){
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int perimeter = sc.nextInt();
        int side = perimeter / 4;
        System.out.println("The length of the side is " + side + " whose perimeter is " + perimeter + "\n");
    }
}