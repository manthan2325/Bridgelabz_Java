/*
Problem 5 - Java Methods Extras
Write a program where the user thinks of a number between 1 and 100 and the computer guesses it by adjusting its search range based on user feedback (H, L, or C).
Hint => 
1. Create a method generateGuess(int min, int max) to pick a random number within the current range.
2. Create a method getFeedback(Scanner sc) to read whether the guess is High (H), Low (L), or Correct (C).
3. Create a method getNextRange(int guess, char feedback, int min, int max) to narrow the bounds.
4. Repeat guessing in a loop until the user confirms the guess is correct.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Uses iterative range narrowing driven by random guesses within [min, max] and user feedback ('H', 'L', 'C') encapsulated in helper methods.

*/

import java.util.*;

public class NumberGuessingGame {

    /*
     * Generates a random integer guess uniformly within the
     * inclusive range [min, max].
     */
    public static int generateGuess(int min, int max) {
        return min + (int) (Math.random() * (max - min + 1));
    }

    /*
     * Prompts the user for feedback on the current guess and
     * returns the uppercase first character ('H', 'L', or 'C').
     */
    public static char getFeedback(Scanner sc) {

        System.out.print("Enter feedback (H = High, L = Low, C = Correct): ");
        return sc.next().toUpperCase().charAt(0);
    }

    /*
     * Narrows the search bounds [min, max] based on whether
     * the previous guess was too high ('H') or too low ('L').
     */
    public static int[] getNextRange(int guess, char feedback,
                                     int min, int max) {

        /*
         * Adjust upper bound if the guess was too high,
         * or lower bound if the guess was too low.
         */
        if (feedback == 'H') {
            max = guess - 1;
        } else if (feedback == 'L') {
            min = guess + 1;
        }

        return new int[]{min, max};
    }

    /*
     * Entry point: runs the interactive guessing loop until
     * the computer finds the user's number or the range closes.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.

        Scanner sc = new Scanner(System.in);

        System.out.println("Think of a number between 1 and 100.");
        System.out.println("Do not tell me the number!");

        int min = 1;
        int max = 100;
        int attempts = 0;

        /*
         * Repeatedly guess within [min, max], collect feedback,
         * and narrow the bounds until the guess is correct.
         */
        while (min <= max) {

            /*
             * Generate a random guess and increment the attempt counter.
             */
            int guess = generateGuess(min, max);
            attempts++;

            System.out.println("\nComputer's guess: " + guess);

            /*
             * Read user feedback and exit if the guess is correct.
             */
            char feedback = getFeedback(sc);

            if (feedback == 'C') {
                System.out.println("Computer guessed your number!");
                System.out.println("Number of attempts: " + attempts);
                break;
            }

            /*
             * Update the possible range for the next iteration.
             */
            int[] range = getNextRange(guess, feedback, min, max);

            min = range[0];
            max = range[1];
        }

        sc.close();
    }
}