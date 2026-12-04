/*
 * Problem: Look up a value by its key.
 * Run this small example and check the output.
 */
import java.util.*;

public class map_value_lookup {
    public static void main(String[] args) {
        // Use the collection operation and print the result.
        Map<String, Integer> ages = Map.of("Asha", 20, "Ravi", 22);
        System.out.println(ages.get("Ravi"));
    }
}
