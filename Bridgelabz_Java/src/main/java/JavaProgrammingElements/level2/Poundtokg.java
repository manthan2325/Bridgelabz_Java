/*
 * Problem: Write a Java program to convert pounds to kilograms.
 * Run the example and check its output.
 */


import java.util.*;

public class Poundtokg{
    public static void main(String[] args){
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        float pound = sc.nextFloat();
        float kg = pound / 2.2f;
        System.out.println("The " + pound + " pounds is " + kg + " kilograms\n");
    }
}
