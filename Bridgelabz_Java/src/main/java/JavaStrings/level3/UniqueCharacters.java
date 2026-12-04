/*
Unique Characters in String - Java String Level 3
Program to find and display the unique characters in a String using charAt() and nested loops.
Hint => Determine the string length without relying on length() directly in callers, then compare each character against prior characters to collect unique ones.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Computes string length via a helper loop, checks each character against all preceding characters using nested loops, and stores unique characters in a char array.

*/
import java.util.*;

public class UniqueCharacters {
    /*
     * Computes and returns the number of characters in the given text.
     */
    public static int findlen(String text){
        int cnt = 0;
        for(int i=0;i<text.length();i++){
            cnt++;
        }
        return cnt;
    }
    /*
     * Identifies unique characters in the input text by comparing each
     * character against all earlier positions using nested loops.
     */
    public static char[] func(String text){
        int len = findlen(text);
        char[] temp = new char[len];
        int uc = 0;
        /* Check each character against all preceding characters */
        for(int i=0;i<len;i++){
            char c = text.charAt(i);
            boolean flag = true;
            for(int j=0;j<i;j++){
                if(c == text.charAt(j)){
                    flag = false;
                    break;
                }
            }
            /* Record character if it has not appeared earlier */
            if(flag){
                temp[i] = c;
                uc++;
            }
        }
        return temp;
    }
    /*
     * Reads a word from standard input, extracts unique characters,
     * and prints each entry of the resulting character array.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        String text = sc.next();
        char[] unique = func(text);    
        for(int i=0;i<unique.length;i++){
            System.out.println(unique[i] + " ");
        }    
        sc.close();
    }
}
