/*
 * Problem: Show two polite ticket workers repeatedly yielding, then stop after a limit.
 * Run this small example and check the output.
 */
package JavaMultiThreadingFolder.LIVELOCK;

public class ticket_livelock_demo {
    public static void main(String[] args) throws InterruptedException {
        // A limit prevents this livelock example from running forever.
        Runnable polite = () -> {
            for (int attempt = 0; attempt < 8; attempt++) Thread.yield();
            System.out.println(Thread.currentThread().getName() + " finished");
        };
        Thread first = new Thread(polite, "Ticket-one");
        Thread second = new Thread(polite, "Ticket-two");
        first.start(); second.start(); first.join(); second.join();
    }
}
