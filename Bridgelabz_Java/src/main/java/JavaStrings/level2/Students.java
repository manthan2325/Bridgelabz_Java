/*
Student Voting Eligibility Checker - Java String Level 2
Program to generate random 2-digit ages for n students, check voting eligibility (age >= 18), and display the results in tabular format.
Hint => Generate random ages in a 1D int array, evaluate voting eligibility in a 2D String array ("true"/"false"), and display the table.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Generates random 2-digit ages using Math.random(), evaluates voting eligibility against age 18 into a 2D String array, and prints the results in a table.

*/

import java.util.Scanner;

public class Students {

    /*
     * Generates random 2-digit student ages (10 to 59) for n students
     * and returns them in a 1D integer array.
     */
    public static int[] func(int n){
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = 10 + (int)(Math.random() * 50);
        }
        return arr;
    }
    /*
     * Evaluates voting eligibility for each student age and returns a 2D String
     * array containing the age and "true" or "false".
     */
    public static String[][] Student(int[] arr){
        int n = arr.length;
        String[][] result = new String[n][2];
        /* Check if age is negative, under 18, or 18 and above */
        for(int i=0;i<n;i++){
            int age = arr[i];
            result[i][0] = String.valueOf(age);
            if(age < 0){
                result[i][1] = "false";
            }else if(age  < 18){
                result[i][1] = "false";
            }else{
                result[i][1] = "true";
            }
        }
        return result;
    }
    /*
     * Displays the 2D array of student numbers, ages, and voting eligibility
     * in tabular format.
     */
    public static void displayResult(String[][] result) {

        System.out.println("\nStudent\tAge\tCan Vote");
        System.out.println("-------------------------");

        for (int i = 0; i < result.length; i++) {

            System.out.println(
                    (i + 1) + "\t" +
                    result[i][0] + "\t" +
                    result[i][1]
            );
        }
    }
    /*
     * Main method to read the number of students, generate ages,
     * determine voting eligibility, and display the result table.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] age = func(n);
        String[][] result = Student(age);
        displayResult(result);

        sc.close();
    }
}
