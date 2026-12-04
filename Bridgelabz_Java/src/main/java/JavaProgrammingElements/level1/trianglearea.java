/*
 * Problem: Write a Java program to find the area of a triangle.
 * Run the example and check its output.
 */


import java.util.Scanner;

public class trianglearea{
    public static void main(String[] args){
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int base = sc.nextInt();
        int height = sc.nextInt();
        int area = (base * height) / 2;
        System.out.println("The area of triangle with base " + base + " and height " + height + " is " + area);
    }
}