/*
Problem 6 - File and Input Reader Stream Level 1
Write a program to copy the contents of one file to another file using FileReader and FileWriter.
Hint => 
1. Open the source file with FileReader and the destination file with FileWriter.
2. Read characters from source and write them to destination in a loop.
3. Close both streams and print a success message.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Reads characters from source file and writes them to destination file; copies file content.

*/ 

import java.io.*;

public class CopyFileContent {
    /* 
     * Multi-line comment:
     * Reads one character at a time from the source and writes it to the destination.
     * Character streams handle text files correctly across platforms.
     * Both streams are closed via try-with-resources after the copy completes.
     */
    public static void main(String[] args) {
        // Handle the error and show what happened.
        String source = "data.txt";
        String destination = "copy_of_data.txt";
        try (FileReader fr = new FileReader(source);
             FileWriter fw = new FileWriter(destination)) {
            int ch;
            while ((ch = fr.read()) != -1) {
                fw.write(ch);
            }
            System.out.println("File copied successfully from " + source + " to " + destination);
        } catch (FileNotFoundException e) {
            System.out.println("Source file not found: " + source);
        } catch (IOException e) {
            System.out.println("Error copying file: " + e.getMessage());
        }
    }
}
