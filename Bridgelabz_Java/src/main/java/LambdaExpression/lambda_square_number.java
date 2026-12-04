/*
 * Problem: Use a lambda to square a number.
 * Run this small example and check the output.
 */
import java.util.*;

public class lambda_square_number {
    public static void main(String[] args) {
        // Use the collection operation and print the result.
        java.util.function.Function<Integer, Integer> square = value -> value * value;
        System.out.println(square.apply(5));
    }
}
