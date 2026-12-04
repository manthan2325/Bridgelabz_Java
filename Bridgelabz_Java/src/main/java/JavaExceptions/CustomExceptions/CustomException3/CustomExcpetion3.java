/*
 * Problem: Demonstrate how Custom Excpetion3 can be handled with Java exceptions.
 * Run the example and check its output.
 */

package JavaExceptions.CustomExceptions.CustomException3;

import java.io.*;
public class CustomExcpetion3 
{
    // Handle the error and show what happened.
    
    public static void main(String[] args) 
    {
        try
        {
            int a =5/0;
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
}
