/*
 * Problem: Count product work safely with AtomicInteger and two threads.
 * Run this small example and check the output.
 */
package JavaMultiThreadingFolder.AtmoicStudent;

public class product_atomic_counter {
    public static void main(String[] args) throws InterruptedException {
        // AtomicInteger keeps increments safe across both threads.
        java.util.concurrent.atomic.AtomicInteger count = new java.util.concurrent.atomic.AtomicInteger();
        Runnable work = () -> { for (int i = 0; i < 9; i++) count.incrementAndGet(); };
        Thread first = new Thread(work); Thread second = new Thread(work);
        first.start(); second.start(); first.join(); second.join();
        System.out.println("Product count: " + count.get());
    }
}
