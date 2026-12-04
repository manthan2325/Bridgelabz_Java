/*
Problem 1 - File and Input Reader Stream Level 1
Write a program to read the contents of a text file line by line using FileReader and display it.
Hint => 
1. Wrap a FileReader in a BufferedReader for efficient line-by-line reading.
2. Use readLine() in a loop until it returns null and print each line.
3. Close the reader in a finally block or with try-with-resources.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Uses BufferedReader over FileReader to read a file line by line and print each line; handles FileNotFoundException.

*/ 

import java.io.*;

public class ReadFileLineByLine {
    /* 
     * Multi-line comment:
     * FileReader reads characters from a file; buffering with BufferedReader makes line reads efficient.
     * try-with-resources ensures the reader is closed automatically even if an exception occurs.
     * Prints every line of the file to the console.
     */
    public static void main(String[] args) {
        // Handle the error and show what happened.
        String fileName = "data.txt";
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
