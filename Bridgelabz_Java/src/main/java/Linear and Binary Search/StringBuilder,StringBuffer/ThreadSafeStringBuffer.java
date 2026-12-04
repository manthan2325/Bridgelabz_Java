/*
Problem 4 - StringBuilder and StringBuffer Level 1
Write a program to demonstrate that StringBuffer is thread-safe by appending from a synchronized block.
Hint => 
1. Create a shared StringBuffer object.
2. Use a synchronized block on the StringBuffer while appending from multiple threads.
3. Start two threads that append text and print the final buffer content after they finish.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: StringBuffer methods are synchronized; explicit synchronized block coordinates concurrent appends; thread-safe.

*/ 

public class ThreadSafeStringBuffer {
    /* 
     * Multi-line comment:
     * StringBuffer is designed to be thread-safe; its methods are synchronized.
     * An additional synchronized block guarantees ordering when multiple threads append together.
     * Suitable for multi-threaded string building where StringBuilder is not safe.
     */
    public static void main(String[] args) throws InterruptedException {
        // Run the task and observe the thread output.
        StringBuffer buffer = new StringBuffer();
        Thread t1 = new Thread(() -> {
            synchronized (buffer) {
                buffer.append("Thread1-");
            }
        });
        Thread t2 = new Thread(() -> {
            synchronized (buffer) {
                buffer.append("Thread2-");
            }
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Final buffer : " + buffer);
    }
}
