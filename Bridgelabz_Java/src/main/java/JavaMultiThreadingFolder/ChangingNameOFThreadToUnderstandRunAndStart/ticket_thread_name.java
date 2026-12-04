/*
 * Problem: Give a ticket worker thread a name and print it.
 * Run this small example and check the output.
 */
package JavaMultiThreadingFolder.ChangingNameOFThreadToUnderstandRunAndStart;

public class ticket_thread_name {
    public static void main(String[] args) throws InterruptedException {
        // Name the worker before starting it.
        Thread worker = new Thread(() -> System.out.println(Thread.currentThread().getName()));
        worker.setName("Ticket-worker");
        worker.start(); worker.join();
    }
}
