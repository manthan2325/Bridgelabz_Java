/*
 * Problem: Let a course child class run as a Runnable without extending Thread.
 * Run this small example and check the output.
 */
package JavaMultiThreadingFolder.StudentAndPerson;

public class course_runnable_child {
    static class Person { final String name; Person(String name) { this.name = name; } }
    static class Worker extends Person implements Runnable {
        Worker(String name) { super(name); }
        public void run() { System.out.println(name + " is running"); }
    }
    public static void main(String[] args) throws InterruptedException {
        // Runnable works even though Worker already extends Person.
        Thread thread = new Thread(new Worker("Course"));
        thread.start(); thread.join();
    }
}
