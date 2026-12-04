/*
Rock Paper Scissors Game - Java String Level 2
Program to play Rock-Paper-Scissors between the user and computer for multiple games and display per-game results and win percentages.
Hint => Use Math.random() to generate computer choices, compare choices to determine winners, and return win percentages in a 2D String array.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Simulates the requested number of rounds using Math.random() for computer moves, tracks win counts, and computes formatted win percentages in a 2D array.

*/

import java.util.*;

public class RockPaperScissors {

    /*
     * Generates a random choice ("Rock", "Paper", or "Scissors") for the computer
     * using Math.random() scaled to three integer outcomes (0, 1, 2).
     */
    public static String getComputerChoice() {

        int choice = (int)(Math.random() * 3);

        if (choice == 0) {
            return "Rock";
        } else if (choice == 1) {
            return "Paper";
        } else {
            return "Scissors";
        }
    }

    /*
     * Determines the winner of a single round ("Draw", "Player", or "Computer")
     * based on standard Rock-Paper-Scissors rules.
     */
    public static String findWinner(String player, String computer) {

        if (player.equals(computer)) {
            return "Draw";
        }

        if ((player.equals("Rock") && computer.equals("Scissors")) ||
            (player.equals("Paper") && computer.equals("Rock")) ||
            (player.equals("Scissors") && computer.equals("Paper"))) {

            return "Player";
        }

        return "Computer";
    }

    /*
     * Calculates win percentages for both Player and Computer and returns them
     * formatted to two decimal places in a 2D String array.
     */
    public static String[][] calculateStats(int playerWins,
                                            int computerWins,
                                            int totalGames) {

        double playerPercentage =
                (playerWins * 100.0) / totalGames;

        double computerPercentage =
                (computerWins * 100.0) / totalGames;

        String[][] stats = new String[2][2];

        stats[0][0] = "Player";
        stats[0][1] = String.format("%.2f", playerPercentage);

        stats[1][0] = "Computer";
        stats[1][1] = String.format("%.2f", computerPercentage);

        return stats;
    }

    /*
     * Displays the per-round game results and the overall win percentage
     * statistics in tabular format.
     */
    public static void displayResults(String[] players,
                                      String[] computers,
                                      String[] winners,
                                      String[][] stats) {

        System.out.println("\nGame Results");
        System.out.println("----------------------------------------------");
        System.out.println("Game\tPlayer\t\tComputer\tWinner");
        System.out.println("----------------------------------------------");

        for (int i = 0; i < players.length; i++) {

            System.out.println(
                    (i + 1) + "\t" +
                    players[i] + "\t\t" +
                    computers[i] + "\t\t" +
                    winners[i]
            );
        }

        System.out.println("\nWin Statistics");
        System.out.println("-----------------------------");
        System.out.println("Player\t\tWin Percentage");
        System.out.println("-----------------------------");

        for (int i = 0; i < stats.length; i++) {
            System.out.println(
                    stats[i][0] + "\t\t" +
                    stats[i][1] + "%"
            );
        }
    }

    /*
     * Main method to read the number of games, run each round,
     * accumulate win counts, and display final statistics.
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take number of games
        System.out.print("Enter number of games: ");
        int numberOfGames = sc.nextInt();

        String[] players = new String[numberOfGames];
        String[] computers = new String[numberOfGames];
        String[] winners = new String[numberOfGames];

        int playerWins = 0;
        int computerWins = 0;

        for (int i = 0; i < numberOfGames; i++) {

            System.out.println("\nGame " + (i + 1));
            System.out.print("Enter Rock, Paper or Scissors: ");

            String player = sc.next();

            // Convert first letter to uppercase
            player = player.substring(0, 1).toUpperCase()
                    + player.substring(1).toLowerCase();

            String computer = getComputerChoice();

            String winner = findWinner(player, computer);

            players[i] = player;
            computers[i] = computer;
            winners[i] = winner;

            if (winner.equals("Player")) {
                playerWins++;
            } else if (winner.equals("Computer")) {
                computerWins++;
            }
        }

        // Calculate final statistics
        String[][] stats = calculateStats(
                playerWins,
                computerWins,
                numberOfGames
        );

        // Display all results
        displayResults(
                players,
                computers,
                winners,
                stats
        );

        sc.close();
    }
}