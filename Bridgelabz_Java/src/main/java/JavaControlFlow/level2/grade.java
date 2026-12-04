/*
Problem 3 - Java Control Flow Level 2
Write a program to input marks in 3 subjects (Physics, Chemistry, and Maths), compute the average percentage, and calculate the grade and remarks as per the grading guidelines.
Hint => 
Take user input in double for Physics, Chemistry, and Maths marks.
Compute the average percentage as (physics + chemistry + maths) / 3.
Use an if-else-if ladder to assign grade (A, B, C, D, E, or R) and corresponding remarks based on the average.
Display the average mark, grade, and remarks.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Compute the mean of three subject scores and map the percentage to a grade and remark using a descending if-else-if ladder.

*/

import java.util.Scanner;

public class grade {
    /*
     * Main method to read marks for three subjects, compute the average,
     * and print the resulting grade and remarks.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);

        /* Read marks for Physics, Chemistry, and Maths */
        System.out.print("Enter Physics marks: ");
        double physics = sc.nextDouble();

        System.out.print("Enter Chemistry marks: ");
        double chemistry = sc.nextDouble();

        System.out.print("Enter Maths marks: ");
        double maths = sc.nextDouble();

        /* Compute average percentage across the 3 subjects */
        double average = (physics + chemistry + maths) / 3;

        String grade;
        String remarks;

        /* Determine grade and remarks from average score thresholds */
        if (average >= 80) {
            grade = "A";
            remarks = "Level 4, above agency-normalized standards";

        } else if (average >= 70) {
            grade = "B";
            remarks = "Level 3, at agency-normalized standards";
        } else if (average >= 60) {
            grade = "C";
            remarks = "Level 2, below, but approaching agency-normalized standards";

        } else if (average >= 50) {
            grade = "D";
            remarks = "Level 1, well below agency-normalized standards";

        } else if (average >= 40) {
            grade = "E";
            remarks = "Level 1-, too below agency-normalized standards";

        } else {
            grade = "R";
            remarks = "Remedial standards";
        }

        /* Print computed average, grade, and remarks */
        System.out.println("Average Mark = " + average + "%");
        System.out.println("Grade = " + grade);
        System.out.println("Remarks = " + remarks);

        sc.close();
    }
}