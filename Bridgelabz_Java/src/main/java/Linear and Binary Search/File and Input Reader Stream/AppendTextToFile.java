/*
Problem 7 - File and Input Reader Stream Level 1
Write a program to append text to an existing file without overwriting its current content.
Hint => 
1. Open the file with FileWriter in append mode (second argument true).
2. Write new lines of text to the end of the file.
3. Read and print the whole file to confirm the text was appended.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: FileWriter with append=true adds content at end of file; then reads back the full file to verify.

*/ 

import java.io.*;

public class AppendTextToFile {
    /* 
     * Multi-line comment:
     * FileWriter(fileName, true) opens the file in append mode so existing data is preserved.
     * New content is written after the existing end of file.
     * The file is then read back to confirm the append operation.
     */
    public static void main(String[] args) {
        // Handle the error and show what happened.
        String fileName = "output.txt";
        String appended = "\nAppended line: Java File I/O practice";
        try (FileWriter fw = new FileWriter(fileName, true)) {
            fw.write(appended);
            System.out.println("Text appended to file successfully.");
        } catch (IOException e) {
            System.out.println("Error appending to file: " + e.getMessage());
        }
        System.out.println("\nFile content after append:");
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
