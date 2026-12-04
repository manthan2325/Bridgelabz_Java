/*
 * Problem: Demonstrate how File Reader Exc can be handled with Java exceptions.
 * Run the example and check its output.
 */

package JavaExceptions.JavaExceptionQuestions;

import java.io.FileReader;
import java.io.IOException;

public class FileReaderExc {
    public static void main(String[] args) {
        // Handle the error and show what happened.
        try {
            FileReader reader = new FileReader("data.txt");
            reader.close();
        } catch (IOException e) {
            System.out.println("Unable to access the file.");
        }
    }
}