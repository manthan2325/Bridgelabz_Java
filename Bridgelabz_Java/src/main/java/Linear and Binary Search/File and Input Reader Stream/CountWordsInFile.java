/*
Problem 4 - File and Input Reader Stream Level 1
Write a program to count the number of words in a text file using Scanner.
Hint => 
1. Pass a File object to Scanner to read tokens separated by whitespace.
2. Use hasNext() and next() in a loop to count every word.
3. Print the total word count and close the scanner.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Scanner tokenizes the file by whitespace and counts tokens; O(words) time.

*/ 

import java.io.*;
import java.util.Scanner;

public class CountWordsInFile {
    /* 
     * Multi-line comment:
     * Scanner breaks the file into tokens using whitespace as the default delimiter.
     * Each next() call retrieves one word; the counter tracks total words.
     * Closing the scanner releases the underlying file handle.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        String fileName = "data.txt";
        int wordCount = 0;
        try (Scanner sc = new Scanner(new File(fileName))) {
            while (sc.hasNext()) {
                sc.next();
                wordCount++;
            }
            System.out.println("Total words in file : " + wordCount);
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        }
    }
}
