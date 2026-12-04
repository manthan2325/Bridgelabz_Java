/*
 * Problem: Let a product child class run as a Runnable without extending Thread.
 * Run this small example and check the output.
 */
package JavaMultiThreadingFolder.StudentAndPerson;

public class product_runnable_child {
    static class Person { final String name; Person(String name) { this.name = name; } }
    static class Worker extends Person implements Runnable {
        Worker(String name) { super(name); }
        public void run() { System.out.println(name + " is running"); }
    }
    public static void main(String[] args) throws InterruptedException {
        // Runnable works even though Worker already extends Person.
        Thread thread = new Thread(new Worker("Product"));
        thread.start(); thread.join();
    }
}
