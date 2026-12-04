/*
 * Problem: Demonstrate Thead Using Run3 with Java threads.
 * Run the example and check its output.
 */

package JavaMultiThreadingFolder.MakingBasicThread;

public class TheadUsingRun3 
{
    // Run the task and observe the thread output.
    public static void main(String[] args) 
    {
        Thread t = new Thread(()->{System.out.println("Hello from A"); System.out.println("Hello from B"); });
        t.run();
        System.out.println("Hello from C");
       
    }
}