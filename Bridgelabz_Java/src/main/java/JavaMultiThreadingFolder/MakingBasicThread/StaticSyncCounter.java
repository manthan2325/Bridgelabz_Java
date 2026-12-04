/*
 * Problem: Demonstrate Static Sync Counter with Java threads.
 * Run the example and check its output.
 */

package JavaMultiThreadingFolder.MakingBasicThread;

public class StaticSyncCounter 
{
    // Run the task and observe the thread output.
    private static int count = 0;

    public static synchronized void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}
