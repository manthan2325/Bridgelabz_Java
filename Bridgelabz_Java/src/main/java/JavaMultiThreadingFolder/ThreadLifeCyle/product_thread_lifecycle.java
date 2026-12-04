/*
 * Problem: Observe the life cycle states of a product thread.
 * Run this small example and check the output.
 */
package JavaMultiThreadingFolder.ThreadLifeCyle;

public class product_thread_lifecycle {
    public static void main(String[] args) throws InterruptedException {
        // Check the thread state before and after it runs.
        Thread worker = new Thread(() -> System.out.println("Product task"));
        System.out.println(worker.getState());
        worker.start(); worker.join();
        System.out.println(worker.getState());
    }
}
