/*
 * Problem: Wait for two vehicle workers using CyclicBarrier.
 * Run this small example and check the output.
 */
package JavaMultiThreadingFolder.CyclicBarriers;

public class vehicle_cyclic_barrier {
    public static void main(String[] args) throws InterruptedException {
        // Both workers wait before moving to the next step.
        java.util.concurrent.CyclicBarrier barrier = new java.util.concurrent.CyclicBarrier(2);
        Runnable work = () -> {
            try { System.out.println("Vehicle ready"); barrier.await(); System.out.println("go"); }
            catch (Exception error) { System.out.println(error.getMessage()); }
        };
        Thread first = new Thread(work); Thread second = new Thread(work);
        first.start(); second.start(); first.join(); second.join();
    }
}
