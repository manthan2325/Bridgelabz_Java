/*
Problem 19 - File and Input Reader Stream Level 1
Write a program to read raw bytes from a file using InputStream.
Hint => 
1. Open the file with FileInputStream.
2. Read bytes into a buffer and print them.
3. Close the stream after reading.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: FileInputStream reads raw byte data from a file; suitable for binary files.

*/ 

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class InputStream {
/* 
 * Multi-line comment:
 * Reads raw bytes from a file using FileInputStream.
 */
    public static void main(String[] args){
        // Handle the error and show what happened.
        try(BufferedReader br = new BufferedReader(
            new InputStreamReader(
                new FileInputStream("data.txt"),
                StandardCharsets.UTF_8))){
            String line;
            while((line = br.readLine()) != null){
                System.out.println(line);
            }
        } catch (Exception e) {
            System.out.println("Error found : " + e);
        }
    }
}
