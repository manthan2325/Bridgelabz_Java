/*
 * Problem: Show two polite course workers repeatedly yielding, then stop after a limit.
 * Run this small example and check the output.
 */
package JavaMultiThreadingFolder.LIVELOCK;

public class course_livelock_demo {
    public static void main(String[] args) throws InterruptedException {
        // A limit prevents this livelock example from running forever.
        Runnable polite = () -> {
            for (int attempt = 0; attempt < 7; attempt++) Thread.yield();
            System.out.println(Thread.currentThread().getName() + " finished");
        };
        Thread first = new Thread(polite, "Course-one");
        Thread second = new Thread(polite, "Course-two");
        first.start(); second.start(); first.join(); second.join();
    }
}
