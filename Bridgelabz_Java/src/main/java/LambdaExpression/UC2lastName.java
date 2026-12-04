/*
 * Problem: Validate UC2last Name with a lambda expression.
 * Run the example and check its output.
 */


@FunctionalInterface 
interface lastName{
    boolean isValid(String name);
}
public class UC2lastName {
    public static void main(String[] args) {
        // Use the sample values to show the result.
        lastName func = name -> name != null && name.matches("^[a-zA-Z]{2,}[A-Z]$");
        System.out.println(func.isValid("Man"));
        System.out.println(func.isValid("maN"));
    }
}
