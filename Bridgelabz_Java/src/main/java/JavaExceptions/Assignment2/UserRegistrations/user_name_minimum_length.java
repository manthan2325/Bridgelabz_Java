/*
 * Problem: Reject a user name shorter than three letters.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.UserRegistrations;

public class user_name_minimum_length {
    public static void main(String[] args) {
        // Validate this field before registering the user.
        String value = "Al";
        try {
            if (value.length() < 3) throw new IllegalArgumentException("Invalid registration value");
            System.out.println("Accepted: " + value);
        } catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
        }
    }
}
