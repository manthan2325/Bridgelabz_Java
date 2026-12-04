/*
 * Problem: Store and read text with a generic Box.
 * Run this small example and check the output.
 */
public class store_and_read_text_generic_box {
    static class Box<T> { private final T value; Box(T value) { this.value = value; } T get() { return value; } }
    public static void main(String[] args) {
        // Read the value without a cast.
        Box<String> box = new Box<>("Java");
        System.out.println(box.get());
    }
}
