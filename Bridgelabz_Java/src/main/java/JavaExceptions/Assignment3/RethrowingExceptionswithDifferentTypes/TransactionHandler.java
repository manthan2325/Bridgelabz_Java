/*
 * Problem: Demonstrate how Transaction Handler can be handled with Java exceptions.
 * Run the example and check its output.
 */

package JavaExceptions.Assignment3.RethrowingExceptionswithDifferentTypes;

class TransactionException extends Exception {
    public TransactionException(String message) {
        super(message);
    }
}

class InvalidTransactionException extends Exception {
    public InvalidTransactionException(String message) {
        super(message);
    }
}

public class TransactionHandler {

    public void processTransaction(double amount)
            throws TransactionException, InvalidTransactionException {

        if (amount < 0) {
            throw new InvalidTransactionException(
                "Negative amount: " + amount
            );
        }

        if (amount == 0) {
            throw new TransactionException(
                "Zero amount is not allowed"
            );
        }
    }

    public void handleTransaction(double amount)
            throws TransactionException {

        try {
            processTransaction(amount);

        } catch (InvalidTransactionException e) {
            throw new TransactionException(
                "Failed processing transaction: " + e.getMessage()
            );

        } catch (TransactionException e) {
            System.err.println("Transaction error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // Handle the error and show what happened.
        TransactionHandler handler = new TransactionHandler();

        try {
            handler.handleTransaction(-100);
        } catch (TransactionException e) {
            System.err.println(e.getMessage());
        }
    }
}