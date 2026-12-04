/*
 * Problem: Swap two positions in a generic list.
 * Run this small example and check the output.
 */
public class swap_two_positions_generic_list {
    static <T> void swap(java.util.List<T> values, int a, int b) {
        T saved = values.get(a); values.set(a, values.get(b)); values.set(b, saved);
    }
    public static void main(String[] args) {
        // Keep the element type while swapping.
        java.util.List<String> names = new java.util.ArrayList<>(java.util.List.of("A", "B"));
        swap(names, 0, 1); System.out.println(names);
    }
}
