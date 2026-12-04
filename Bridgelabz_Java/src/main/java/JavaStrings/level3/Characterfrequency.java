/*
Character Frequency (Single-Occurrence Filter) - Java String Level 3
Program to compute character frequencies in a String using charAt() and store characters with frequency 1 in a 2D String array.
Hint => Use a 256-element integer array indexed by ASCII value via charAt(), then populate a 2D String array for characters whose count equals 1.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Counts ASCII character frequencies in a 256-size array using charAt() and stores characters occurring once along with their frequency in a 2D String array.

*/

import java.util.*;

public class Characterfrequency {
    /*
     * Counts ASCII character frequencies in the input string and
     * records characters with a frequency of 1 in a 2D String array.
     */
    public static String[][] func(String s){
        int n = s.length();
        /* Frequency table for 256 ASCII characters */
        int[] freqc = new int[256];
        /* First pass: count occurrences of each character */
        for(int i=0;i<n;i++){
            char c = s.charAt(i);
            freqc[c]++;
        }
        String[][] temp = new String[n][2];
        /* Second pass: store characters with frequency == 1 */
        for(int i=0;i<n;i++){
            char c = s.charAt(i);
            if(freqc[c] == 1){
                temp[i][0] = String.valueOf(c);
                temp[i][1] = String.valueOf(freqc[c]);
            }
        }
        return temp;
    }
    /*
     * Reads a token from standard input, computes character frequencies,
     * and prints each entry from the resulting 2D array.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String[][] freq = func(s);
        for(int i=0;i<freq.length;i++){
            System.out.println("character is: " + freq[i][0]);
            System.out.println("frequency is: " + freq[i][1]);
        }        
        sc.close();
    }
}
