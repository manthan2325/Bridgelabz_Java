/*
 * Problem: Accept a valid user name.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment2.UserRegistrations;

public class accept_valid_user_name {
    public static void main(String[] args) {
        // Validate this field before registering the user.
        String value = "Asha";
        try {
            if (value.length() < 3) throw new IllegalArgumentException("Invalid registration value");
            System.out.println("Accepted: " + value);
        } catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
        }
    }
}
