/*
 * Problem: Demonstrate Life Cycle13 with Java threads.
 * Run the example and check its output.
 */

package JavaMultiThreadingFolder.MakingBasicThread;



public class LifeCycle13 {
    public static void main(String[] args) throws InterruptedException {
        // Run the task and observe the thread output.

        Thread t = new Thread(() -> {
            System.out.println("Worker is executing");
        });

        System.out.println("Before start: " + t.getState());

        t.start();

        t.join();

        System.out.println("After join: " + t.getState());
    }
}
