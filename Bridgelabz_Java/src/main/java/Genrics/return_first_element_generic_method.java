/*
 * Problem: Return the first element with a generic method.
 * Run this small example and check the output.
 */
public class return_first_element_generic_method {
    static <T> T first(java.util.List<T> values) { return values.get(0); }
    public static void main(String[] args) {
        // The returned value keeps its type.
        String name = first(java.util.List.of("Asha", "Ravi"));
        System.out.println(name);
    }
}
