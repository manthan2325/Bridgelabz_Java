/*
 * Problem: Reject a phone number with the wrong length.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.UserRegistrations;

public class reject_phone_number_wrong_length {
    public static void main(String[] args) {
        // Validate this field before registering the user.
        String value = "123";
        try {
            if (value.length() != 10) throw new IllegalArgumentException("Invalid registration value");
            System.out.println("Accepted: " + value);
        } catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
        }
    }
}
