/*
 * Problem: Demonstrate how Arthematic Exception can be handled with Java exceptions.
 * Run the example and check its output.
 */

package JavaExceptions.JavaExceptionQuestions;
import java.io.*;

public class ArthematicException 
{
    // Handle the error and show what happened.
    public static void main (String [] args)
    {
        try
            {
                int a = 5/0;
                System.out.println(a);
            }
        catch(ArithmeticException e)
            {
                System.out.println("cant divide by 0");
                System.out.println(e.getMessage());
                System.out.println(e.getClass().getSimpleName());
            }
        System.out.println("Program completed.");
    }
}
