/*
 * Problem: Reject an age above a reasonable limit.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment1.CustomExceptionAge;

public class reject_age_above_reasonable_limit {
    static class InvalidAgeException extends Exception {
        InvalidAgeException(String message) { super(message); }
    }
    public static void main(String[] args) {
        // Apply the age rule before accepting the person.
        int age = 140;
        try {
            if (age > 120) throw new InvalidAgeException("Age does not meet the rule");
            System.out.println("Age accepted");
        } catch (InvalidAgeException error) {
            System.out.println(error.getMessage());
        }
    }
}
