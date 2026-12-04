/*
 * Problem: Print arrays of different types with one generic method.
 * Run this small example and check the output.
 */
public class generic_array_printing {
    static <T> void print(T[] values) { for (T value : values) System.out.println(value); }
    public static void main(String[] args) {
        // Reuse the method for text and numbers.
        print(new String[]{"A", "B"});
        print(new Integer[]{1, 2});
    }
}
