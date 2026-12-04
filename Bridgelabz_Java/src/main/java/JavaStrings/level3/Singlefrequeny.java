/*
First Non-Repeating Character - Java String Level 3
Program to find the first non-repeating (unique) character in a String using an ASCII frequency array.
Hint => Count character frequencies in a 256-size array, then scan the String in order to return the first character with count 1.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Builds a 256-element ASCII frequency table in a first pass, then scans the string from left to right to return the first character with frequency 1 (or '\0' if none).

*/
import java.util.*;

public class Singlefrequeny {
    /*
     * Finds and returns the first character in the string whose total
     * frequency is 1, or '\0' if every character repeats.
     */
    public static char func(String s){
        /* ASCII frequency table */
        int[] hash = new int[256];
        int n = s.length();
        /* First pass: count occurrences of each character */
        for(int i=0;i<n;i++){
            char c = s.charAt(i);
            hash[c]++;
        }
        /* Second pass: find the first character with count == 1 */
        for(int i=0;i<n;i++){
            char c = s.charAt(i);
            if(hash[c] == 1){
                return c;
            }
        }
        return '\0';
    }
    /*
     * Reads a line of text, finds the first unique character,
     * and prints it or reports that no unique character exists.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        char firstunique = func(s);
        if(firstunique == '\0'){
            System.out.println("No character");
        }else{
            System.out.println("character is: " + firstunique);
        }
        sc.close();
    }
}
