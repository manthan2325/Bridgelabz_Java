/*
BMI Calculator and Status Table - Java String Level 3
Program to calculate the Body Mass Index (BMI) of a group of persons and display their height, weight, BMI, and BMI status.
Hint => Store weight and height (cm) in a 2D double array, compute BMI = weight / (height_m * height_m), classify status, and store results in a 2D String array.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Stores input weights and heights in a 2D double array, converts height to metres to compute BMI and status into a 2D String array, and prints a formatted table.

*/
import java.util.Scanner;

public class BMI {

    /*
     * Determines the BMI category string ("Underweight", "Normal",
     * "Overweight", or "Obese") based on standard BMI thresholds.
     */
    public static String bmistatus(double bmi) {

        if (bmi < 18.5) {
            return "Underweight";

        } else if (bmi < 25) {
            return "Normal";

        } else if (bmi < 30) {
            return "Overweight";

        } else {
            return "Obese";
        }
    }

    /*
     * Computes BMI and status for each person in the input 2D array
     * and returns a 2D String array with height, weight, BMI, and status.
     */
    public static String[][] func1(double[][] arr) {

        int n = arr.length;

        String[][] temp = new String[n][4];

        /* Process each person's weight and height */
        for (int i = 0; i < n; i++) {

            double weight = arr[i][0];
            double heightincm = arr[i][1];

            /* Convert height from centimetres to metres */
            double heightinm = heightincm / 100;

            /* Calculate BMI using weight / (height^2) */
            double bmi = weight / (heightinm * heightinm);

            /* Populate row with height, weight, BMI, and status */
            temp[i][0] = String.valueOf(heightincm);
            temp[i][1] = String.valueOf(weight);
            temp[i][2] = String.valueOf(bmi);
            temp[i][3] = bmistatus(bmi);
        }

        return temp;
    }

    /*
     * Prints the 2D String array containing each person's height,
     * weight, BMI, and status in a tab-separated table.
     */
    public static void func2(String[][] result) {

        System.out.println("Person\tHeight\tWeight\tBMI\tStatus");

        for (int i = 0; i < result.length; i++) {

            System.out.println(
                    (i + 1) + "\t" +
                    result[i][0] + "\t" +
                    result[i][1] + "\t" +
                    result[i][2] + "\t" +
                    result[i][3]
            );
        }
    }

    /*
     * Reads the number of persons along with their weights and heights,
     * computes BMI details, and displays the resulting table.
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        double[][] arr = new double[n][2];

        // Take weight and height
        for (int i = 0; i < n; i++) {

            arr[i][0] = sc.nextDouble(); // Weight
            arr[i][1] = sc.nextDouble(); // Height
        }

        // Calculate BMI
        String[][] result = func1(arr);

        // Display result
        func2(result);

        sc.close();
    }
}