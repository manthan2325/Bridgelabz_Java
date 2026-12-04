/*
Problem 2 - Java Arrays Level 2
Create a program to find the youngest and tallest among 3 friends (Amar, Akbar, and Anthony)
based on their ages and heights.
Hint => 
1. Store the 3 friends' names, ages, and heights in ArrayList collections.
2. Loop 3 times to take user input for each friend's age and height (in cm).
3. Initialize youngestIndex and tallestIndex to 0, then iterate through indices 1 to 2 to find the minimum age and maximum height.
4. Display the youngest friend and the tallest friend along with their respective age and height.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Uses parallel ArrayList collections for names, ages, and heights and tracks the minimum age and maximum height indices.

*/

import java.util.ArrayList; // Import ArrayList.
import java.util.Scanner; // Import Scanner.

public class YoungestTallestFriends {
    /* Main method to collect ages and heights of 3 friends and determine the youngest and tallest */
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in); // Create Scanner object.

        ArrayList<String> names = new ArrayList<>(); // Store names.
        ArrayList<Integer> ages = new ArrayList<>(); // Store ages.
        ArrayList<Double> heights = new ArrayList<>(); // Store heights.

        /* Initialize the names list for the three friends */
        names.add("Amar");
        names.add("Akbar");
        names.add("Anthony");

        /* Read age and height inputs for each of the three friends */
        for (int i = 0; i < 3; i++) {

            System.out.print("Enter age of " + names.get(i) + ": "); // Ask for age.
            int age = input.nextInt(); // Read age.
            ages.add(age); // Store age.

            System.out.print("Enter height of " + names.get(i) + " in cm: "); // Ask for height.
            double height = input.nextDouble(); // Read height.
            heights.add(height); // Store height.
        }

        /* Assume the first friend is both youngest and tallest initially */
        int youngestIndex = 0;
        int tallestIndex = 0;

        /* Compare remaining friends to update youngestIndex and tallestIndex */
        for (int i = 1; i < 3; i++) {

            // Find the youngest friend.
            if (ages.get(i) < ages.get(youngestIndex)) {
                youngestIndex = i;
            }

            // Find the tallest friend.
            if (heights.get(i) > heights.get(tallestIndex)) {
                tallestIndex = i;
            }
        }

        /* Display the youngest and tallest friends */
        System.out.println("The youngest friend is " + names.get(youngestIndex)
                + " with age " + ages.get(youngestIndex));

        // Display the tallest friend.
        System.out.println("The tallest friend is " + names.get(tallestIndex)
                + " with height " + heights.get(tallestIndex) + " cm");

        input.close(); // Close Scanner.
    }
}