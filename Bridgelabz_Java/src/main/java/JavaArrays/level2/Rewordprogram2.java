/*
Problem 4 - Java Arrays Level 2
Create a program to store all digits of a number in a dynamically resized array
(increasing capacity by 10 whenever full) and find the largest and second largest digits.
Hint => 
1. Read the number as a String and initialize an int array digits of size maxDigit = 10.
2. Loop through each character of the input string, converting it to a digit.
3. When index equals maxDigit, increase maxDigit by 10 and resize digits using Arrays.copyOf().
4. Traverse the populated digits array to find the largest and second largest digits without sorting.
5. Display the largest and second largest digits.
Name : Manthan Hanchate
Date : 24-09-2026
Approach: Reads the number as a String, dynamically grows the int[] array by 10 using Arrays.copyOf(), and tracks the top two digits in a single pass.

*/
import java.util.*;
public class Rewordprogram2
{
    /* Main method to read a number, dynamically resize the digit array, and find the top two digits */
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        String s = sc.nextLine();
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;
        
        /* Parse each character into digits[], expanding capacity by 10 when full */
        while (index != s.length()) {

            if (index == maxDigit) {
                /* Increase maxDigit by 10 and copy existing elements into a larger array */
                maxDigit += 10;
                
                // lets see Arrays.copyOf() method
                // The Arrays.copyOf() method is a built-in method in the java.util.Arrays class that allows you to create a new array by copying elements from an existing array. It takes two parameters: the original array and the new length of the array. It returns a new array containing the copied elements. Here's an example of how to use it:
                // int[] originalArray = {1, 2, 3, 4, 5};
                // int newLength = 10;
                // int[] newArray = Arrays.copyOf(originalArray, newLength);
                // In this example, newArray will contain the elements {1, 2, 3, 4, 5, 0, 0, 0, 0, 0}, with the remaining elements initialized to their default value (0 for int).
                // so if we wanted to use this here then we would do it like this
                int [] temp = Arrays.copyOf(digits, maxDigit);
                // we could have also have first made a temp for the maxdigit ran a loop to store the and restored it in the digits
                digits = temp;
                // will our code work as it is now?
                // 
                
            }
            int number = Character.getNumericValue(s.charAt(index));
            digits[index] = number % 10;
            index++;
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        /* Find the largest and second largest distinct digits in a single pass */
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }

        System.out.println("Largest digit: " + largest);
        System.out.println("Second largest digit: " + secondLargest);
        

    }
}
