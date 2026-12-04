/*
 * Problem: Demonstrate Extending The Thread Class5 with Java threads.
 * Run the example and check its output.
 */

package JavaMultiThreadingFolder.CreatingThreadClassExtending;


class MyThread extends Thread
{
    @Override
    public void run()
    {
        System.out.println("Hello from A");
        System.out.println("Hello from B");
    }
}
public class ExtendingTheThreadClass5 {
    // Run the task and observe the thread output.
    public static void main(String[] args) 
    {
        MyThread t = new MyThread();
        t.start();
        System.out.println("Hello from C");
    }
}
