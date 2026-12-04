/*
 * Problem: Observe the life cycle states of a vehicle thread.
 * Run this small example and check the output.
 */
package JavaMultiThreadingFolder.ThreadLifeCyle;

public class vehicle_thread_lifecycle {
    public static void main(String[] args) throws InterruptedException {
        // Check the thread state before and after it runs.
        Thread worker = new Thread(() -> System.out.println("Vehicle task"));
        System.out.println(worker.getState());
        worker.start(); worker.join();
        System.out.println(worker.getState());
    }
}
