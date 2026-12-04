/*
 * Problem: Run a ticket task by extending Thread.
 * Run this small example and check the output.
 */
package JavaMultiThreadingFolder.CreatingThreadClassExtending;

public class ticket_thread_subclass {
    static class Worker extends Thread {
        public void run() { System.out.println("Ticket worker running"); }
    }
    public static void main(String[] args) throws InterruptedException {
        // start() runs the worker on another thread.
        Worker worker = new Worker();
        worker.start(); worker.join();
    }
}
