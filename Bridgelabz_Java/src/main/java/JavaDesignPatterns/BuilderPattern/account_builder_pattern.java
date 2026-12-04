/*
 * Problem: Use the builder pattern for a simple account example.
 * Run this small example and check the output.
 */
package JavaDesignPatterns.BuilderPattern;

public class account_builder_pattern {
    static class Item {
        final String name;
        final int amount;
        private Item(Builder builder) { name = builder.name; amount = builder.amount; }
        static class Builder {
            String name;
            int amount;
            Builder name(String value) { name = value; return this; }
            Builder amount(int value) { amount = value; return this; }
            Item build() { return new Item(this); }
        }
    }
    public static void main(String[] args) {
        // Set each value before building the final object.
        Item item = new Item.Builder().name("Account").amount(5).build();
        System.out.println(item.name + " " + item.amount);
    }
}
