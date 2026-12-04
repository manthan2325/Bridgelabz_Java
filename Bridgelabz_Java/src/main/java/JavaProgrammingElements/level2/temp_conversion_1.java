/*
 * Problem: Write a Java program to convert between Celsius and Fahrenheit.
 * Run the example and check its output.
 */

import java.util.*;

public class temp_conversion_1{
    public static void main(String[] args){
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        float temp_in_fahrenheit = sc.nextFloat();
        float temp_in_celsius = (temp_in_fahrenheit - 32) * 5/9;
        System.out.println("The " + temp_in_fahrenheit + " fahrenheit is " + temp_in_celsius + " celsius\n");
    }
}