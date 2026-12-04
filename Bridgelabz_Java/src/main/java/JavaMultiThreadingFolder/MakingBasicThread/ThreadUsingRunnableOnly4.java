/*
 * Problem: Demonstrate Thread Using Runnable Only4 with Java threads.
 * Run the example and check its output.
 */

package JavaMultiThreadingFolder.MakingBasicThread;



public class ThreadUsingRunnableOnly4 {
    public static void main(String[] args) {
        // Run the task and observe the thread output.

        Runnable task = new Runnable() {
            @Override
            public void run() {
                System.out.println("Hello from A");
                System.out.println("Hello from B");
            }
        };

        Thread t = new Thread(task);
        t.start();
        System.out.println("We can also use this syntax to create a thread using lambda expression");
        Runnable task2 = () -> {
            System.out.println("Hello from C");
            System.out.println("Hello from D");
        };
        Thread t2 = new Thread(task2);
        t2.start();
    }
}

