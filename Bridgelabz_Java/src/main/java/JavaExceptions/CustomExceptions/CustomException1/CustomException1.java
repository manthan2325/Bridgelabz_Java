/*
 * Problem: Demonstrate how Custom Exception1 can be handled with Java exceptions.
 * Run the example and check its output.
 */

package JavaExceptions.CustomExceptions.CustomException1;
import java.io.*;

public class CustomException1 
{
    // Handle the error and show what happened.
    public static void main (String [] args)
    {
        try
            {
                Validage(16);
            }
        catch(InvalidAgeException e)
            {
                System.out.println(e.getMessage());
            }
    }
    static void Validage(int age) throws InvalidAgeException
    {
        if(age<18)
        {
            throw new InvalidAgeException("Hiii this is invalid age less than 18");
        }
        System.out.println("Age is valid");
    }
    
}
class InvalidAgeException extends Exception
    {
        public InvalidAgeException(String message)
        {
            super(message);
        }
    }