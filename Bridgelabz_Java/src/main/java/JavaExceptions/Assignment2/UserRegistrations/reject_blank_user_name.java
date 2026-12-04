/*
 * Problem: Reject a blank user name.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.UserRegistrations;

public class reject_blank_user_name {
    public static void main(String[] args) {
        // Validate this field before registering the user.
        String value = "";
        try {
            if (value.isBlank()) throw new IllegalArgumentException("Invalid registration value");
            System.out.println("Accepted: " + value);
        } catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
        }
    }
}
