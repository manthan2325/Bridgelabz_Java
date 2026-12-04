/*
 * Problem: Reject a withdrawal from an empty account.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment1.BankingSystem;

public class reject_withdrawal_from_empty_account {
    static class BankException extends Exception {
        BankException(String message) { super(message); }
    }
    public static void main(String[] args) {
        // Check the amount before changing the account balance.
        int balance = 0, amount = 1;
        try {
            if (amount > balance) throw new BankException("Transaction not allowed");
            System.out.println("New balance: " + (balance - amount));
        } catch (BankException error) {
            System.out.println(error.getMessage());
        }
    }
}
