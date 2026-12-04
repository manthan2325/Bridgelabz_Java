/*
 * Problem: Check the minimum age for a senior discount.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment1.CustomExceptionAge;

public class check_minimum_age_senior_discount {
    static class InvalidAgeException extends Exception {
        InvalidAgeException(String message) { super(message); }
    }
    public static void main(String[] args) {
        // Apply the age rule before accepting the person.
        int age = 59;
        try {
            if (age < 60) throw new InvalidAgeException("Age does not meet the rule");
            System.out.println("Age accepted");
        } catch (InvalidAgeException error) {
            System.out.println(error.getMessage());
        }
    }
}
