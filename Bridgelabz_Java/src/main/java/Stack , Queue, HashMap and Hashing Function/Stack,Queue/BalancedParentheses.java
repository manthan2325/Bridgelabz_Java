/*
Problem 8 - Stack and Queue Level 1
Write a program to check for balanced parentheses using a stack.
Hint => 
1. Read an expression string.
2. Push opening brackets onto the stack; on a closing bracket, pop and verify the match.
3. Balanced if the stack is empty at the end and no mismatch occurred.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Push opening brackets; pop and match on closing; balanced iff stack empty and all matched; O(n).

*/ 

import java.util.Stack;

public class BalancedParentheses {
    /* 
     * Multi-line comment:
     * Each opening bracket is pushed. A closing bracket must match the most recent unmatched
     * opening bracket (top of stack). If the stack is empty at the end, all brackets are paired.
     * Runs in O(n) time with O(n) auxiliary stack space.
     */
    static boolean isBalanced(String expr) {
        Stack<Character> st = new Stack<>();
        for (char c : expr.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') st.push(c);
            else if (c == ')' || c == '}' || c == ']') {
                if (st.isEmpty()) return false;
                char top = st.pop();
                if ((c == ')' && top != '(') || (c == '}' && top != '{') || (c == ']' && top != '[')) return false;
            }
        }
        return st.isEmpty();
    }
    public static void main(String[] args) {
        // Go through the values one by one.
        String[] exprs = {"()[]{}", "([)]", "{[]}", "("};
        for (String e : exprs) {
            System.out.println(e + ": " + (isBalanced(e) ? "Balanced" : "Not Balanced"));
        }
    }
}
