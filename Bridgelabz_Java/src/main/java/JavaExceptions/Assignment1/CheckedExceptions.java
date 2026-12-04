/*
 * Problem: Demonstrate how Checked Exceptions can be handled with Java exceptions.
 * Run the example and check its output.
 */

package JavaExceptions.Assignment1;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CheckedExceptions {
    public static void main(String[] args) {
        // Handle the error and show what happened.
        try (BufferedReader reader =
                 new BufferedReader(new FileReader("data.txt"))) {

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("File not found");
        }
    }
}