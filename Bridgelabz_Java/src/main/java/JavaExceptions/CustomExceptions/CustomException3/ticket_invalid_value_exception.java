/*
 * Problem: Throw a custom exception when a ticket value is invalid.
 * Run this small example and check the output.
 */
package JavaExceptions.CustomExceptions.CustomException3;

public class ticket_invalid_value_exception {
    static class InvalidValueException extends Exception {
        InvalidValueException(String message) { super(message); }
    }
    static void check(int value) throws InvalidValueException {
        if (value < 0) throw new InvalidValueException("Invalid ticket value");
    }
    public static void main(String[] args) {
        // Catch the custom exception instead of stopping the program.
        try { check(-7); System.out.println("valid"); }
        catch (InvalidValueException error) { System.out.println(error.getMessage()); }
    }
}
