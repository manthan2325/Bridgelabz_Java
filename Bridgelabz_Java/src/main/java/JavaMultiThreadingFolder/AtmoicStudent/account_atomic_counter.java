/*
 * Problem: Count account work safely with AtomicInteger and two threads.
 * Run this small example and check the output.
 */
package JavaMultiThreadingFolder.AtmoicStudent;

public class account_atomic_counter {
    public static void main(String[] args) throws InterruptedException {
        // AtomicInteger keeps increments safe across both threads.
        java.util.concurrent.atomic.AtomicInteger count = new java.util.concurrent.atomic.AtomicInteger();
        Runnable work = () -> { for (int i = 0; i < 5; i++) count.incrementAndGet(); };
        Thread first = new Thread(work); Thread second = new Thread(work);
        first.start(); second.start(); first.join(); second.join();
        System.out.println("Account count: " + count.get());
    }
}
