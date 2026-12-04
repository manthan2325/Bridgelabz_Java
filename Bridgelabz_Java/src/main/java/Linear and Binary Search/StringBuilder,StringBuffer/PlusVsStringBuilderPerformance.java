/*
Problem 5 - StringBuilder and StringBuffer Level 1
Write a program to compare the performance of String concatenation using + versus StringBuilder.
Hint => 
1. Record start time, concatenate strings in a loop using +, record end time.
2. Record start time, build the same string using StringBuilder.append in a loop, record end time.
3. Print both times and observe StringBuilder is faster for many concatenations.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Times '+' concatenation vs StringBuilder in a loop; StringBuilder avoids creating intermediate immutable strings; faster.

*/ 

public class PlusVsStringBuilderPerformance {
    /* 
     * Multi-line comment:
     * Using + in a loop creates a new immutable String on every iteration, copying the growing content.
     * StringBuilder.append mutates one buffer, avoiding repeated allocations and copies.
     * For many concatenations, StringBuilder is significantly faster and uses less memory.
     */
    public static void main(String[] args) {
        // Go through the values one by one.
        int iterations = 50000;
        long start = System.nanoTime();
        String s = "";
        for (int i = 0; i < iterations; i++) {
            s = s + "a";
        }
        long plusTime = System.nanoTime() - start;
        start = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iterations; i++) {
            sb.append("a");
        }
        long sbTime = System.nanoTime() - start;
        System.out.println("Using '+' : " + plusTime + " ns");
        System.out.println("Using StringBuilder : " + sbTime + " ns");
    }
}
