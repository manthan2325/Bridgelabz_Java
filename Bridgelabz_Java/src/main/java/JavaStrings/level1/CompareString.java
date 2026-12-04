/*
Problem 4 - Java String Level 1
Program to compare two strings character by character using charAt().
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Check if both strings have the same length, then iterate through each index comparing characters with charAt() to determine equality.

*/

import java.util.*;

public class CompareString { 

    /*
     * Compares two strings character by character using charAt().
     * Returns false immediately if lengths differ or any character mismatches.
     */
    // Method to compare two strings using charAt()
    public static boolean func(String a,String b){
    int n = a.length();
    int m = b.length();
    if(n != m){
        return false;
    }
    /*
     * Check each character at index i in both strings.
     */
    for(int i=0;i<n;i++){
        if(a.charAt(i) != b.charAt(i)){
            return false;
        }
    }
    return true;
}

    /*
     * Main method: reads two strings from standard input, compares them
     * using func(), and prints whether they are equal.
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Take two strings as input
        String a = sc.next();
        String b = sc.next();
        // Compare using charAt()
        boolean comp = func(a,b);
        // Check whether both methods give the same result
        if(comp){
            System.out.println("String are Equal");
        }else{
            System.out.println("String are not Equal");
        }
        sc.close();
    }
}
