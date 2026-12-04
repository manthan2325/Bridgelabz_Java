/*
 * Problem: Validate UC8Special Character using a regular expression.
 * Run the example and check its output.
 */

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


interface SpecialValidation{
    boolean isValid(String text);
}
public class UC8SpecialCharacter {
    public static void main(String[] args) {
        // Read the input before working out the answer.
        String regex = "^.*[+\\-%_#].*$";
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        SpecialValidation d = text-> {
            Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(text);
            return matcher.matches();
        };
        System.out.println(d.isValid(s));
    }
}
