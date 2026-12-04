/*
 * Problem: Demonstrate how Throwsand Throw can be handled with Java exceptions.
 * Run the example and check its output.
 */

package JavaExceptions.JavaExceptionQuestions;
import java.io.*;

public class ThrowsandThrow 
{
    // Handle the error and show what happened.
    public static void main (String [] args)
    {
        try
            {
                exc();
            }
        catch(IOException e)
            {
                System.out.println(e.getMessage());
            }
    }
    static void exc() throws IOException
    {
        throw new IOException("Hello world! this is an Ioexception");
    }
    
}
