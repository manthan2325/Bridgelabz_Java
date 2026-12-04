/*
 * Problem: Check if a child is old enough for school.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment1.CustomExceptionAge;

public class school_age_check {
    static class InvalidAgeException extends Exception {
        InvalidAgeException(String message) { super(message); }
    }
    public static void main(String[] args) {
        // Apply the age rule before accepting the person.
        int age = 3;
        try {
            if (age < 5) throw new InvalidAgeException("Age does not meet the rule");
            System.out.println("Age accepted");
        } catch (InvalidAgeException error) {
            System.out.println(error.getMessage());
        }
    }
}
