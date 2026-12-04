/*
 * Problem: Demonstrate No SYnc Counter with Java threads.
 * Run the example and check its output.
 */

package JavaMultiThreadingFolder.MakingBasicThread;

public class NoSYncCounter {
    // Run the task and observe the thread output.
    private int count = 0;

    public  void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}
