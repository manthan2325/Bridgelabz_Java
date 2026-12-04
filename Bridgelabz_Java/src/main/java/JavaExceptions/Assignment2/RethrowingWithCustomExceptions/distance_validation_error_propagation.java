/*
 * Problem: Pass a custom validation error for distance through the service method.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.RethrowingWithCustomExceptions;

public class distance_validation_error_propagation {
    static class ValidationException extends Exception {
        ValidationException(String message) { super(message); }
    }
    static void validate(int value) throws ValidationException {
        if (value < 0) throw new ValidationException("Invalid distance");
    }
    static void service(int value) throws ValidationException {
        try { validate(value); }
        catch (ValidationException error) { throw new ValidationException("Service: " + error.getMessage()); }
    }
    public static void main(String[] args) {
        // The caller handles the custom error from the service.
        try { service(-1); }
        catch (ValidationException error) { System.out.println(error.getMessage()); }
    }
}
