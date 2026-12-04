/*
Problem 18 - File and Input Reader Stream Level 1
Write a program to read a file using FileReader and display its contents.
Hint => 
1. Create a FileReader object for the file.
2. Wrap in BufferedReader and read line by line until null.
3. Print each line to console.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Uses FileReader with BufferedReader for efficient character-based file reading.

*/ 
import java.io.FileReader;
import java.io.BufferedReader;

public class FileReaders
{
	/* 
	 * Multi-line comment:
	 * Reads and displays file contents using FileReader and BufferedReader.
	 */
	public static void main(String[] args) {
	    // Handle the error and show what happened.
	    try(BufferedReader br = new BufferedReader(new FileReader("data.txt"))){
	        String line;
	        while((line = br.readLine()) != null){
	            System.out.println(line);
	        }
	    }catch(Exception e){
	        System.out.println("Error occured : " + e);
	    }
	}
}
