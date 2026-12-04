/*
 * Problem: Keep at least ten units in an account.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment1.BankingSystem;

public class keep_at_least_ten_units_account {
    static class BankException extends Exception {
        BankException(String message) { super(message); }
    }
    public static void main(String[] args) {
        // Check the amount before changing the account balance.
        int balance = 50, amount = 45;
        try {
            if (balance - amount < 10) throw new BankException("Transaction not allowed");
            System.out.println("New balance: " + (balance - amount));
        } catch (BankException error) {
            System.out.println(error.getMessage());
        }
    }
}
