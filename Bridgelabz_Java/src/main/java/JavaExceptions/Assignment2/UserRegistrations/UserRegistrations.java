/*
 * Problem: Demonstrate how User Registrations can be handled with Java exceptions.
 * Run the example and check its output.
 */

package JavaExceptions.Assignment2.UserRegistrations;



import java.util.HashSet;
import java.util.Set;

class UserAlreadyExistsException extends Exception {
    public UserAlreadyExistsException(String message) {
        super(message);
    }
}

class UserNotFoundException extends Exception {
    public UserNotFoundException(String message) {
        super(message);
    }
}

class UserService {
    private Set<String> users = new HashSet<>();

    public void registerUser(String username)
            throws UserAlreadyExistsException {

        if (users.contains(username)) {
            throw new UserAlreadyExistsException(
                "User already exists: " + username
            );
        }

        users.add(username);
        System.out.println("User registered: " + username);
    }

    public void checkUserExistence(String username)
            throws UserNotFoundException {

        if (!users.contains(username)) {
            throw new UserNotFoundException(
                "User not found: " + username
            );
        }

        System.out.println("User exists: " + username);
    }
}

public class UserRegistrations {
    public static void main(String[] args) {
        // Handle the error and show what happened.
        UserService service = new UserService();

        try {
            service.registerUser("Asher");
            service.registerUser("Asher");
        } catch (UserAlreadyExistsException e) {
            System.out.println(e.getMessage());
        }

        try {
            service.checkUserExistence("Rahul");
        } catch (UserNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}