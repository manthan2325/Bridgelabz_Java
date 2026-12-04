/*
 * Problem: Make a small generic stack.
 * Run this small example and check the output.
 */
public class make_generic_stack {
    static class Stack<T> {
        private final java.util.Deque<T> values = new java.util.ArrayDeque<>();
        void push(T value) { values.push(value); }
        T pop() { return values.pop(); }
    }
    public static void main(String[] args) {
        // The last value pushed comes out first.
        Stack<Integer> stack = new Stack<>();
        stack.push(1); stack.push(2); System.out.println(stack.pop());
    }
}
