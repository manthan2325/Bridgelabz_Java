/*
 * Problem: Read two weights values from two resources and add them.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.TryWithMultipleResource;

public class weights_resource_sum {
    public static void main(String[] args) {
        // Both Scanner resources close after the try block.
        try (java.util.Scanner first = new java.util.Scanner("8");
             java.util.Scanner second = new java.util.Scanner("9")) {
            System.out.println("weights: " + (first.nextInt() + second.nextInt()));
        }
    }
}
