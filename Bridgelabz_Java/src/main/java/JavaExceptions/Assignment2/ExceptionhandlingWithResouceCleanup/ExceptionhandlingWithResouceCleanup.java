/*
 * Problem: Demonstrate how Exceptionhandling With Resouce Cleanup can be handled with Java exceptions.
 * Run the example and check its output.
 */

package JavaExceptions.Assignment2.ExceptionhandlingWithResouceCleanup;


class MyConnection {
    public void connect() {
        System.out.println("Connection opened");
    }

    public void process() {
        System.out.println("Processing data");
        throw new RuntimeException("Processing failed");
    }

    public void close() {
        System.out.println("Connection closed");
    }
}

public class ExceptionhandlingWithResouceCleanup {
    public static void main(String[] args) {
        // Handle the error and show what happened.
        MyConnection connection = new MyConnection();

        try {
            connection.connect();
            connection.process();

        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            connection.close();
        }
    }
}