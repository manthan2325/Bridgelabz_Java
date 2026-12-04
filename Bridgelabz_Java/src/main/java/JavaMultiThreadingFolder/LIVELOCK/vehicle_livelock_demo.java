/*
 * Problem: Show two polite vehicle workers repeatedly yielding, then stop after a limit.
 * Run this small example and check the output.
 */
package JavaMultiThreadingFolder.LIVELOCK;

public class vehicle_livelock_demo {
    public static void main(String[] args) throws InterruptedException {
        // A limit prevents this livelock example from running forever.
        Runnable polite = () -> {
            for (int attempt = 0; attempt < 6; attempt++) Thread.yield();
            System.out.println(Thread.currentThread().getName() + " finished");
        };
        Thread first = new Thread(polite, "Vehicle-one");
        Thread second = new Thread(polite, "Vehicle-two");
        first.start(); second.start(); first.join(); second.join();
    }
}
