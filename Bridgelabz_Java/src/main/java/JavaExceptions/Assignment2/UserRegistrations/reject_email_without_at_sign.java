/*
 * Problem: Reject an email without an at sign.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.UserRegistrations;

public class reject_email_without_at_sign {
    public static void main(String[] args) {
        // Validate this field before registering the user.
        String value = "wrongmail";
        try {
            if (!value.contains("@")) throw new IllegalArgumentException("Invalid registration value");
            System.out.println("Accepted: " + value);
        } catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
        }
    }
}
