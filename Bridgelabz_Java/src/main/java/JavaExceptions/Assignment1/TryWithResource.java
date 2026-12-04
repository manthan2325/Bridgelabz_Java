/*
 * Problem: Demonstrate how Try With Resource can be handled with Java exceptions.
 * Run the example and check its output.
 */

package JavaExceptions.Assignment1;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TryWithResource {
    public static void main(String[] args) {
        // Handle the error and show what happened.
        try (BufferedReader br =
                 new BufferedReader(new FileReader("info.txt"))) {

            String line = br.readLine();
            if (line != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Error reading file");
        }
    }
}