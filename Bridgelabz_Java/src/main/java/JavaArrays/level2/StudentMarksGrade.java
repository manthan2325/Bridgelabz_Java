/*
Problem 8 - Java Arrays Level 2
Create a program to take input marks of students in 3 subjects (Physics, Chemistry, and Maths)
using 1D arrays, compute their percentage, and assign grades accordingly.
Hint => 
1. Take input for the number of students.
2. Create separate 1D arrays for physics, chemistry, maths, percentage, and grade.
3. Read and validate marks (0 to 100) for each subject per student.
4. Calculate each student's percentage and assign grade (A >= 80, B >= 70, C >= 60, D >= 50, E >= 40, R < 40).
5. Display marks, percentage, and grade for each student.
Name : Manthan Hanchate
Date : 23-09-2026
Approach: Uses parallel 1D arrays for each subject, percentage, and grade with do-while range validation (0-100).

*/

import java.util.Scanner;

public class StudentMarksGrade {
    /* Main method to read subject marks, compute percentages and grades, and display results */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int number = sc.nextInt();

        int[] physics = new int[number];
        int[] chemistry = new int[number];
        int[] maths = new int[number];
        double[] percentage = new double[number];
        char[] grade = new char[number];

        /* Read and validate marks (0-100) for each subject per student */
        for (int i = 0; i < number; i++) {
            System.out.println("Student " + (i + 1));

            do {
                System.out.print("Enter Physics marks: ");
                physics[i] = sc.nextInt();

                if (physics[i] < 0 || physics[i] > 100) {
                    System.out.println("Please enter marks between 0 and 100.");
                }
            } while (physics[i] < 0 || physics[i] > 100);

            do {
                System.out.print("Enter Chemistry marks: ");
                chemistry[i] = sc.nextInt();

                if (chemistry[i] < 0 || chemistry[i] > 100) {
                    System.out.println("Please enter marks between 0 and 100.");
                }
            } while (chemistry[i] < 0 || chemistry[i] > 100);

            do {
                System.out.print("Enter Maths marks: ");
                maths[i] = sc.nextInt();

                if (maths[i] < 0 || maths[i] > 100) {
                    System.out.println("Please enter marks between 0 and 100.");
                }
            } while (maths[i] < 0 || maths[i] > 100);
        }

        /* Compute percentage and determine grade for each student */
        for (int i = 0; i < number; i++) {
            int total = physics[i] + chemistry[i] + maths[i];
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
                    + " | Physics: " + physics[i]
                    + " | Chemistry: " + chemistry[i]
                    + " | Maths: " + maths[i]
                    + " | Percentage: " + percentage[i] + "%"
                    + " | Grade: " + grade[i]);
        }

        sc.close();
    }
}
