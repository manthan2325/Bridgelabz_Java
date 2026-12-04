/*
 * Problem: Update the stock count stored in a Map.
 * Run this small example and check the output.
 */
import java.util.*;

public class update_stock_count_stored_map {
    public static void main(String[] args) {
        // Use the collection operation and print the result.
        Map<String, Integer> stock = new HashMap<>(Map.of("Pen", 4));
        stock.put("Pen", stock.get("Pen") + 2);
        System.out.println(stock);
    }
}
