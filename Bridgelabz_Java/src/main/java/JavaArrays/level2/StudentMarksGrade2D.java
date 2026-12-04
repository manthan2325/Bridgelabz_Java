/*
Problem 9 - Java Arrays Level 2
Create a program to store students' marks in Physics, Chemistry, and Maths using a 2D array,
and compute each student's percentage and grade.
Hint => 
1. Take input for the number of students.
2. Create a 2D array marks[number][3] along with percentage[] and grade[] arrays.
3. Read and validate marks (0 to 100) for all 3 subjects per student.
4. Calculate each student's percentage and assign a grade (A, B, C, D, E, or R).
5. Display the marks, percentage, and grade for each student.
Name : Manthan Hanchate
Date : 23-09-2026
Approach: Uses a 2D int array to store 3 subject marks per student and parallel 1D arrays for percentage and grade.

*/

import java.util.Scanner;

public class StudentMarksGrade2D {
    /* Main method to collect 3-subject marks in a 2D array, compute percentages and grades, and print results */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int number = sc.nextInt();

        int[][] marks = new int[number][3];
        double[] percentage = new double[number];
        char[] grade = new char[number];

        /* Read and validate marks (0-100) for Physics, Chemistry, and Maths for each student */
        for (int i = 0; i < number; i++) {
            System.out.println("Student " + (i + 1));

            for (int j = 0; j < 3; j++) {
                do {
                    if (j == 0) {
                        System.out.print("Enter Physics marks: ");
                    } else if (j == 1) {
                        System.out.print("Enter Chemistry marks: ");
                    } else {
                        System.out.print("Enter Maths marks: ");
                    }

                    marks[i][j] = sc.nextInt();

                    if (marks[i][j] < 0 || marks[i][j] > 100) {
                        System.out.println("Please enter marks between 0 and 100.");
                    }
                } while (marks[i][j] < 0 || marks[i][j] > 100);
            }
        }

        /* Compute percentage and assign grade based on the 2D marks array */
        for (int i = 0; i < number; i++) {
            int total = marks[i][0] + marks[i][1] + marks[i][2];
            percentage[i] = total / 3.0;

            if (percentage[i] >= 80) {
                grade[i] = 'A';
            } else if (percentage[i] >= 70) {
                grade[i] = 'B';
            } else if (percentage[i] >= 60) {
                grade[i] = 'C';
            } else if (percentage[i] >= 50) {
                grade[i] = 'D';
            } else if (percentage[i] >= 40) {
                grade[i] = 'E';
            } else {
                grade[i] = 'R';
            }
        }

        /* Display marks, percentage, and grade for all students */
        System.out.println("\nStudent Results");
        for (int i = 0; i < number; i++) {
            System.out.println("Student " + (i + 1)
                    + " | Physics: " + marks[i][0]
                    + " | Chemistry: " + marks[i][1]
                    + " | Maths: " + marks[i][2]
                    + " | Percentage: " + percentage[i] + "%"
                    + " | Grade: " + grade[i]);
        }

        sc.close();
    }
}
