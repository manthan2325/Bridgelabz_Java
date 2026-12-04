/*
 * Problem: Give a course worker thread a name and print it.
 * Run this small example and check the output.
 */
package JavaMultiThreadingFolder.ChangingNameOFThreadToUnderstandRunAndStart;

public class course_thread_name {
    public static void main(String[] args) throws InterruptedException {
        // Name the worker before starting it.
        Thread worker = new Thread(() -> System.out.println(Thread.currentThread().getName()));
        worker.setName("Course-worker");
        worker.start(); worker.join();
    }
}
