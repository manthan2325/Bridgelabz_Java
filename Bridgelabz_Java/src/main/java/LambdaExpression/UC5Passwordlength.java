/*
 * Problem: Validate UC5Passwordlength with a lambda expression.
 * Run the example and check its output.
 */



@FunctionalInterface 
interface PasswordValidation{
    boolean isValid(String password);
}
public class UC5Passwordlength {
    public static void main(String[] args) {
        // Use the sample values to show the result.
        PasswordValidation ps = ele -> ele != null && ele.length() >= 8;
        System.out.println(ps.isValid("ManthanHan"));
    }
}
