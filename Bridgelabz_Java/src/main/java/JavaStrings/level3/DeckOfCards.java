/*
Deck of Cards Shuffle and Distribute - Java String Level 3
Program to initialize a 52-card deck, shuffle it randomly, and distribute cards equally among players.
Hint => Combine 4 suits and 13 ranks into "rank of suit" strings, shuffle by swapping with random remaining indices, and deal into a 2D players array if divisible.
Name : Manthan Hanchate
Date : 21-09-2026
Approach: Builds a 52-card deck from suits and ranks, performs a Fisher-Yates style shuffle using Math.random(), and deals cards into a 2D player-card array when evenly divisible.

*/

import java.util.*;

public class DeckOfCards {

    /*
     * Initializes and returns the full deck by combining each suit
     * with every rank in "rank of suit" format.
     */
    public static String[] initializeDeck(String[] suits, String[] ranks) {

        int numOfCards = suits.length * ranks.length;

        String[] deck = new String[numOfCards];

        int index = 0;

        /* Populate deck with all suit and rank combinations */
        for (int i = 0; i < suits.length; i++) {

            for (int j = 0; j < ranks.length; j++) {

                deck[index] = ranks[j] + " of " + suits[i];
                index++;
            }
        }

        return deck;
    }

    /*
     * Shuffles the deck in place by swapping each card with a
     * randomly chosen card from the remaining unshuffled portion.
     */
    public static String[] shuffleDeck(String[] deck) {

        int n = deck.length;

        for (int i = 0; i < n; i++) {

            /* Pick a random index in the range [i, n - 1] */
            int randomCardNumber =
                    i + (int) (Math.random() * (n - i));

            /* Swap current card with the randomly selected card */
            String temp = deck[i];
            deck[i] = deck[randomCardNumber];
            deck[randomCardNumber] = temp;
        }

        return deck;
    }

    /*
     * Distributes numberOfCards equally among numberOfPlayers into
     * a 2D String array, returning null if not evenly divisible.
     */
    public static String[][] distributeCards(String[] deck,
                                               int numberOfCards,
                                               int numberOfPlayers) {

        /* Return null when cards cannot be divided equally */
        if (numberOfCards % numberOfPlayers != 0) {
            return null;
        }

        int cardsPerPlayer = numberOfCards / numberOfPlayers;

        String[][] players = new String[numberOfPlayers][cardsPerPlayer];

        int index = 0;

        /* Assign cards sequentially to each player */
        for (int i = 0; i < numberOfPlayers; i++) {

            for (int j = 0; j < cardsPerPlayer; j++) {

                players[i][j] = deck[index];
                index++;
            }
        }

        return players;
    }

    /*
     * Prints each player's number followed by all cards dealt to them.
     */
    public static void printPlayers(String[][] players) {

        for (int i = 0; i < players.length; i++) {

            System.out.println("\nPlayer " + (i + 1) + ":");

            for (int j = 0; j < players[i].length; j++) {
                System.out.println(players[i][j]);
            }
        }
    }

    /*
     * Sets up suits and ranks, initializes and shuffles the deck,
     * reads distribution inputs, validates them, and prints dealt hands.
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create suits and ranks
        String[] suits = {
            "Hearts", "Diamonds", "Clubs", "Spades"
        };

        String[] ranks = {
            "2", "3", "4", "5", "6", "7", "8",
            "9", "10", "Jack", "Queen", "King", "Ace"
        };

        // Calculate total number of cards
        int numOfCards = suits.length * ranks.length;

        // Initialize the deck
        String[] deck = initializeDeck(suits, ranks);

        // Shuffle the deck
        deck = shuffleDeck(deck);

        System.out.println("Total cards in deck: " + numOfCards);

        System.out.print("Enter number of cards to distribute: ");
        int numberOfCards = sc.nextInt();

        System.out.print("Enter number of players: ");
        int numberOfPlayers = sc.nextInt();

        // Check whether enough cards are available
        if (numberOfCards > numOfCards) {

            System.out.println("Cannot distribute more than "
                    + numOfCards + " cards.");

        } else if (numberOfPlayers <= 0) {

            System.out.println("Number of players must be greater than 0.");

        } else if (numberOfCards % numberOfPlayers != 0) {

            System.out.println("Cards cannot be equally distributed "
                    + "among the players.");

        } else {

            // Distribute the cards
            String[][] players = distributeCards(
                    deck, numberOfCards, numberOfPlayers
            );

            // Print the players and their cards
            printPlayers(players);
        }

        sc.close();
    }
}