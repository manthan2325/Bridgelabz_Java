/*
 * Problem: Reject a payment above the daily limit.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment1.BankingSystem;

public class reject_payment_above_daily_limit {
    static class BankException extends Exception {
        BankException(String message) { super(message); }
    }
    public static void main(String[] args) {
        // Check the amount before changing the account balance.
        int balance = 200, amount = 120;
        try {
            if (amount > 100) throw new BankException("Transaction not allowed");
            System.out.println("New balance: " + (balance - amount));
        } catch (BankException error) {
            System.out.println(error.getMessage());
        }
    }
}
