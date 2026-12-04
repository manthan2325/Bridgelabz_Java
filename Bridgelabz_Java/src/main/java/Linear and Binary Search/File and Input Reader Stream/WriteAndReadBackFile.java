/*
Problem 3 - File and Input Reader Stream Level 1
Write a program to write text to a file using FileWriter and then read it back to verify.
Hint => 
1. Use FileWriter to write a few lines of text into a file and close it.
2. Reopen the file with BufferedReader and print its contents.
3. Confirm that the written content matches what is read back.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Writes sample text with FileWriter then reads and prints it back with BufferedReader to verify persistence.

*/ 

import java.io.*;

public class WriteAndReadBackFile {
    /* 
     * Multi-line comment:
     * FileWriter writes character data to a file; writing then reading back verifies the content.
     * try-with-resources closes both writer and reader automatically.
     * Demonstrates a simple write-then-read cycle on the filesystem.
     */
    public static void main(String[] args) {
        // Handle the error and show what happened.
        String fileName = "output.txt";
        String content = "Hello Bridgelabz\nThis is a FileWriter example\nJava File I/O";
        try (FileWriter fw = new FileWriter(fileName)) {
            fw.write(content);
            System.out.println("Content written to file successfully.");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
        System.out.println("\nReading back the file:");
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
