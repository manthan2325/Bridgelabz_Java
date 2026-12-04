/*
 * Problem: Read two scores values from two resources and add them.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.TryWithMultipleResource;

public class scores_resource_sum {
    public static void main(String[] args) {
        // Both Scanner resources close after the try block.
        try (java.util.Scanner first = new java.util.Scanner("2");
             java.util.Scanner second = new java.util.Scanner("3")) {
            System.out.println("scores: " + (first.nextInt() + second.nextInt()));
        }
    }
}
