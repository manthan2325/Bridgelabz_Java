/*
Problem 2 - File and Input Reader Stream Level 1
Write a program to read a file using BufferedReader's readLine and count the number of lines in the file.
Hint => 
1. Open the file with BufferedReader over FileReader.
2. Read lines one by one and increment a counter until readLine returns null.
3. Print the total line count and close the reader.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Counts lines by reading with BufferedReader until end of stream; O(file size) time.

*/ 

import java.io.*;

public class CountFileLines {
    /* 
     * Multi-line comment:
     * Increments a line counter for every successful readLine() call.
     * BufferedReader reads text efficiently from a character-input stream.
     * Prints the total number of lines present in the file.
     */
    public static void main(String[] args) {
        // Handle the error and show what happened.
        String fileName = "data.txt";
        int lineCount = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            while (br.readLine() != null) {
                lineCount++;
            }
            System.out.println("Total lines in file : " + lineCount);
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
