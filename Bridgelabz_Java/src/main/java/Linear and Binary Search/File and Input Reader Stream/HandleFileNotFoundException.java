/*
Problem 9 - File and Input Reader Stream Level 1
Write a program to demonstrate handling of FileNotFoundException when reading a missing file.
Hint => 
1. Attempt to open a file that does not exist using FileReader.
2. Catch FileNotFoundException and print a user-friendly message.
3. Ensure the program continues running after the exception is handled.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Tries to read a nonexistent file, catches FileNotFoundException, and prints a friendly message without crashing.

*/ 

import java.io.*;

public class HandleFileNotFoundException {
    /* 
     * Multi-line comment:
     * Opening a nonexistent file with FileReader throws FileNotFoundException.
     * The catch block handles it gracefully and prints an informative message.
     * Program execution continues normally after the exception is caught.
     */
    public static void main(String[] args) {
        // Handle the error and show what happened.
        String fileName = "nonexistent.txt";
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Oops! The file \"" + fileName + "\" does not exist.");
        } catch (IOException e) {
            System.out.println("I/O error: " + e.getMessage());
        }
        System.out.println("Program continues after handling the exception.");
    }
}
