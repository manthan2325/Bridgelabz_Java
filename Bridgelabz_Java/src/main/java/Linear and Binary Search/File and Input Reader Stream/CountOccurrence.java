/*
Problem 17 - File and Input Reader Stream Level 1
Write a program to count occurrences of a word in a text file.
Hint => 
1. Open the file using FileReader and BufferedReader.
2. Read each line and split into words; compare with target word.
3. Increment counter on match and print total count.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Reads file line by line and tallies word frequency; O(file size).

*/ 
import java.io.BufferedReader;
import java.io.FileReader;

public class CountOccurrence {
/* 
 * Multi-line comment:
 * Counts how many times a specific word appears in a text file.
 */
    public static void main(String[] args) {
        // Handle the error and show what happened.
        String target = "the";          // the word to search for
        int count = 0;

        try (BufferedReader br = new BufferedReader(new FileReader("data.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] words = line.split("\\s+");      // split on one or more spaces
                for (String w : words) {
                    if (w.equalsIgnoreCase(target)) {     // compare content, ignore case
                        count++;
                    }
                }
            }
            System.out.println("Word '" + target + "' appears " + count + " times");
        } catch (Exception e) {
            System.out.println("Error found : " + e);
        }
    }
}
