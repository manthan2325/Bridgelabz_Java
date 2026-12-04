/*
 * Problem: Validate UC7Password3 with a lambda expression.
 * Run the example and check its output.
 */


@FunctionalInterface 
interface UC7Validate{
    boolean isValid(String ele);
}
public class UC7Password3 {
    public static void main(String[] args) {
        // Use the sample values to show the result.
        UC7Validate s = ele -> ele != null && ele.matches("^.*[0-9]{1,}.*$");
        System.out.println(s.isValid("Manthan7"));
        System.out.println(s.isValid("7777Manthan"));

    }
}
