/*
 * Problem: Demonstrate Counter with Java threads.
 * Run the example and check its output.
 */

package JavaMultiThreadingFolder.MakingBasicThread;



class Counter {
    // Run the task and observe the thread output.
    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}