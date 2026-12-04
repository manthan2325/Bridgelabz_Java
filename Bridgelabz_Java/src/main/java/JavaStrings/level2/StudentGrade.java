/*
Student PCM Scorecard & Grade Calculator - Java String Level 2
Program to generate random 2-digit PCM marks for students, compute total, average, and percentage, assign grades (A-R), and display a scorecard.
Hint => Generate random marks with Math.random(), compute rounded totals/averages/percentages in a 2D double array, and map percentage ranges to letter grades.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Generates random 2-digit Physics, Chemistry, and Maths scores, computes rounded aggregate metrics in a 2D double array, assigns grades by percentage thresholds, and prints a formatted scorecard.

*/

import java.util.*;

public class StudentGrade {

    /*
     * Generates random 2-digit marks (10 to 99) for Physics, Chemistry,
     * and Maths for each student in a 2D integer array.
     */
    public static int[][] generateMarks(int numberOfStudents) {

        int[][] marks = new int[numberOfStudents][3];

        for (int i = 0; i < numberOfStudents; i++) {

            // Generate 2-digit marks from 10 to 99
            marks[i][0] = 10 + (int)(Math.random() * 90); // Physics
            marks[i][1] = 10 + (int)(Math.random() * 90); // Chemistry
            marks[i][2] = 10 + (int)(Math.random() * 90); // Maths
        }

        return marks;
    }

    /*
     * Calculates total, average, and percentage for each student from their PCM marks
     * and rounds average and percentage to two decimal places.
     */
    public static double[][] calculateResults(int[][] marks) {

        double[][] result = new double[marks.length][3];

        for (int i = 0; i < marks.length; i++) {

            int total = marks[i][0] + marks[i][1] + marks[i][2];

            double average = total / 3.0;

            double percentage = (total / 300.0) * 100;

            // Round average and percentage to 2 decimal places
            average = Math.round(average * 100.0) / 100.0;
            percentage = Math.round(percentage * 100.0) / 100.0;

            result[i][0] = total;
            result[i][1] = average;
            result[i][2] = percentage;
        }

        return result;
    }

    /*
     * Assigns a letter grade (A through E, or R) to each student
     * based on their calculated percentage.
     */
    public static String[][] calculateGrade(double[][] result) {

        String[][] grades = new String[result.length][1];

        for (int i = 0; i < result.length; i++) {

            double percentage = result[i][2];

            if (percentage >= 80) {
                grades[i][0] = "A";
            } else if (percentage >= 70) {
                grades[i][0] = "B";
            } else if (percentage >= 60) {
                grades[i][0] = "C";
            } else if (percentage >= 50) {
                grades[i][0] = "D";
            } else if (percentage >= 40) {
                grades[i][0] = "E";
            } else {
                grades[i][0] = "R";
            }
        }

        return grades;
    }

    /*
     * Displays the complete student scorecard including subject marks,
     * totals, averages, percentages, and grades in tabular format.
     */
    public static void displayScoreCard(int[][] marks,
                                        double[][] result,
                                        String[][] grades) {

        System.out.println("\nStudent Score Card");
        System.out.println(
                "Student\tPhysics\tChemistry\tMaths\tTotal\tAverage\tPercentage\tGrade"
        );

        System.out.println(
                "--------------------------------------------------------------------------"
        );

        for (int i = 0; i < marks.length; i++) {

            System.out.println(
                    (i + 1) + "\t" +
                    marks[i][0] + "\t" +
                    marks[i][1] + "\t\t" +
                    marks[i][2] + "\t" +
                    (int) result[i][0] + "\t" +
                    result[i][1] + "\t" +
                    result[i][2] + "%\t\t" +
                    grades[i][0]
            );
        }
    }

    /*
     * Main method to read the number of students, generate marks,
     * compute results and grades, and display the scorecard.
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take number of students
        System.out.print("Enter number of students: ");
        int numberOfStudents = sc.nextInt();

        // Generate PCM marks
        int[][] marks = generateMarks(numberOfStudents);

        // Calculate total, average and percentage
        double[][] result = calculateResults(marks);

        // Calculate grade
        String[][] grades = calculateGrade(result);

        // Display final scorecard
        displayScoreCard(marks, result, grades);

        sc.close();
    }
}