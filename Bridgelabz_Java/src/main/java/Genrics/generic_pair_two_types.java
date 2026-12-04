/*
 * Problem: Store two different types in a generic Pair.
 * Run this small example and check the output.
 */
public class generic_pair_two_types {
    static class Pair<K, V> { final K key; final V value; Pair(K key, V value) { this.key = key; this.value = value; } }
    public static void main(String[] args) {
        // Each type has its own place in the pair.
        Pair<String, Integer> pair = new Pair<>("Age", 20);
        System.out.println(pair.key + " " + pair.value);
    }
}
