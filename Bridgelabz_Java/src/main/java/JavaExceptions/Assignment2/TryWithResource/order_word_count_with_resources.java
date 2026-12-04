/*
 * Problem: Read the order data with try-with-resources and count its words.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.TryWithResource;

public class order_word_count_with_resources {
    public static void main(String[] args) {
        // The Scanner closes automatically after this block.
        try (java.util.Scanner scanner = new java.util.Scanner("java spring sql")) {
            int count = 0;
            while (scanner.hasNext()) { scanner.next(); count++; }
            System.out.println("Order words: " + count);
        }
    }
}
