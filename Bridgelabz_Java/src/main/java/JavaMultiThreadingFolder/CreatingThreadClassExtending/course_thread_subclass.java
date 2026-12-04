/*
 * Problem: Run a course task by extending Thread.
 * Run this small example and check the output.
 */
package JavaMultiThreadingFolder.CreatingThreadClassExtending;

public class course_thread_subclass {
    static class Worker extends Thread {
        public void run() { System.out.println("Course worker running"); }
    }
    public static void main(String[] args) throws InterruptedException {
        // start() runs the worker on another thread.
        Worker worker = new Worker();
        worker.start(); worker.join();
    }
}
