/*
 * Problem: Reject a negative withdrawal.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment1.BankingSystem;

public class reject_negative_withdrawal {
    static class BankException extends Exception {
        BankException(String message) { super(message); }
    }
    public static void main(String[] args) {
        // Check the amount before changing the account balance.
        int balance = 100, amount = -2;
        try {
            if (amount < 0) throw new BankException("Transaction not allowed");
            System.out.println("New balance: " + (balance - amount));
        } catch (BankException error) {
            System.out.println(error.getMessage());
        }
    }
}
