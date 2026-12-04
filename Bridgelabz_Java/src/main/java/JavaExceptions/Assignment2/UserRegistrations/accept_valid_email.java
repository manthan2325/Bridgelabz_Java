/*
 * Problem: Accept a valid email.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.UserRegistrations;

public class accept_valid_email {
    public static void main(String[] args) {
        // Validate this field before registering the user.
        String value = "user@example.com";
        try {
            if (!value.contains("@")) throw new IllegalArgumentException("Invalid registration value");
            System.out.println("Accepted: " + value);
        } catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
        }
    }
}
