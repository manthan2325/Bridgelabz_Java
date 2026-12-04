/*
 * Problem: Use the decorator pattern for a simple account example.
 * Run this small example and check the output.
 */
package JavaDesignPatterns.DecoratorPattern;

public class account_decorator_pattern {
    interface Action { String result(); }
    static class Basic implements Action { public String result() { return "Account"; } }
    static class Decorated implements Action {
        private final Action action;
        Decorated(Action action) { this.action = action; }
        public String result() { return "[" + action.result() + "]"; }
    }
    public static void main(String[] args) {
        // Wrap the basic action to add one more behavior.
        Action action = new Decorated(new Basic());
        System.out.println(action.result());
    }
}
