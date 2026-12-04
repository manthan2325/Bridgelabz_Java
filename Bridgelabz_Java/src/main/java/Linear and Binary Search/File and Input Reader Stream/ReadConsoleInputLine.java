/*
Problem 5 - File and Input Reader Stream Level 1
Write a program to read user input from the console using InputStreamReader and BufferedReader.
Hint => 
1. Wrap System.in in an InputStreamReader, then in a BufferedReader.
2. Prompt the user and read a line of text using readLine().
3. Print the entered text back to the console.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: InputStreamReader bridges byte stream System.in to character stream; BufferedReader reads a line of console input.

*/ 

import java.io.*;

public class ReadConsoleInputLine {
    /* 
     * Multi-line comment:
     * InputStreamReader converts the byte stream System.in into characters.
     * BufferedReader.readLine() reads one full line typed by the user.
     * The entered text is echoed back to the console.
     */
    public static void main(String[] args) {
        // Handle the error and show what happened.
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.print("Enter your name: ");
            String name = br.readLine();
            System.out.println("Hello, " + name);
        } catch (IOException e) {
            System.out.println("Error reading input: " + e.getMessage());
        }
    }
}
