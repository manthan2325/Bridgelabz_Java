/*
 * Problem: Sum a list of numbers using a bounded wildcard.
 * Run this small example and check the output.
 */
public class sum_list_numbers_bounded_wildcard {
    static double sum(java.util.List<? extends Number> values) {
        double total = 0; for (Number value : values) total += value.doubleValue(); return total;
    }
    public static void main(String[] args) {
        // Both integer and decimal lists can be summed.
        System.out.println(sum(java.util.List.of(2, 3)));
        System.out.println(sum(java.util.List.of(1.5, 2.5)));
    }
}
