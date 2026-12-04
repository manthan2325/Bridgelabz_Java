/*
 * Problem: Read two amounts values from two resources and add them.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.TryWithMultipleResource;

public class amounts_resource_sum {
    public static void main(String[] args) {
        // Both Scanner resources close after the try block.
        try (java.util.Scanner first = new java.util.Scanner("10");
             java.util.Scanner second = new java.util.Scanner("11")) {
            System.out.println("amounts: " + (first.nextInt() + second.nextInt()));
        }
    }
}
