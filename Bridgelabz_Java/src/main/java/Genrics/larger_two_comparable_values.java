/*
 * Problem: Find the larger of two comparable values.
 * Run this small example and check the output.
 */
public class larger_two_comparable_values {
    static <T extends Comparable<T>> T larger(T first, T second) { return first.compareTo(second) >= 0 ? first : second; }
    public static void main(String[] args) {
        // Comparable lets the method compare both values.
        System.out.println(larger(4, 9));
        System.out.println(larger("cat", "dog"));
    }
}
