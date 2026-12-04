/*
 * Problem: Close two course resources using try-with-resources and custom cleanup.
 * Run this small example and check the output.
 */
package JavaExceptions.Assignment3.CombiningResourceswithCustomCleanup;

public class course_resource_cleanup {
    static class Resource implements AutoCloseable {
        private final String name;
        Resource(String name) { this.name = name; }
        void use() { System.out.println("Using " + name); }
        public void close() { System.out.println("Closing " + name); }
    }
    public static void main(String[] args) {
        // Java closes the second resource before the first one.
        try (Resource first = new Resource("course one");
             Resource second = new Resource("course two")) {
            first.use(); second.use();
        }
    }
}
