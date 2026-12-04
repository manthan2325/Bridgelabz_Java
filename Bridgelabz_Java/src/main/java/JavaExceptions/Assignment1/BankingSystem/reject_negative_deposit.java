/*
 * Problem: Reject a negative deposit.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment1.BankingSystem;

public class reject_negative_deposit {
    static class BankException extends Exception {
        BankException(String message) { super(message); }
    }
    public static void main(String[] args) {
        // Check the amount before changing the account balance.
        int balance = 100, amount = -5;
        try {
            if (amount < 0) throw new BankException("Transaction not allowed");
            System.out.println("New balance: " + (balance - amount));
        } catch (BankException error) {
            System.out.println(error.getMessage());
        }
    }
}
