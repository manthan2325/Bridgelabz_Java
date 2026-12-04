/*
 * Problem: Reject a password shorter than eight characters.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.UserRegistrations;

public class password_minimum_length {
    public static void main(String[] args) {
        // Validate this field before registering the user.
        String value = "short";
        try {
            if (value.length() < 8) throw new IllegalArgumentException("Invalid registration value");
            System.out.println("Accepted: " + value);
        } catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
        }
    }
}
