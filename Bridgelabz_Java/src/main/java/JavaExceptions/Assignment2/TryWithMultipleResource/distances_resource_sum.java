/*
 * Problem: Read two distances values from two resources and add them.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.TryWithMultipleResource;

public class distances_resource_sum {
    public static void main(String[] args) {
        // Both Scanner resources close after the try block.
        try (java.util.Scanner first = new java.util.Scanner("5");
             java.util.Scanner second = new java.util.Scanner("6")) {
            System.out.println("distances: " + (first.nextInt() + second.nextInt()));
        }
    }
}
