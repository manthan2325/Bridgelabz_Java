/*
Problem 8 - File and Input Reader Stream Level 1
Write a program to read a file using Scanner with a custom delimiter and print each token.
Hint => 
1. Create a Scanner over a File and set its delimiter with useDelimiter().
2. Loop using hasNext() and print each token returned by next().
3. Close the scanner after reading all tokens.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Scanner with a custom delimiter splits file content into tokens; prints each token.

*/ 

import java.io.*;
import java.util.Scanner;

public class ReadFileCustomDelimiter {
    /* 
     * Multi-line comment:
     * Scanner's default delimiter is whitespace; useDelimiter() lets us split on any pattern such as a comma.
     * Each call to next() returns the next token matching the delimiter rule.
     * Demonstrates flexible token-based reading of a text file.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        String fileName = "data.txt";
        try (Scanner sc = new Scanner(new File(fileName))) {
            sc.useDelimiter(",");
            System.out.println("Tokens separated by comma:");
            while (sc.hasNext()) {
                System.out.println(sc.next().trim());
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        }
    }
}
