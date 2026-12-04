/*
 * Problem: Read the book data with try-with-resources and count its words.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.TryWithResource;

public class book_word_count_with_resources {
    public static void main(String[] args) {
        // The Scanner closes automatically after this block.
        try (java.util.Scanner scanner = new java.util.Scanner("red blue green")) {
            int count = 0;
            while (scanner.hasNext()) { scanner.next(); count++; }
            System.out.println("Book words: " + count);
        }
    }
}
