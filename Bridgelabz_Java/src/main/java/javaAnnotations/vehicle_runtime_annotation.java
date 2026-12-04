/*
 * Problem: Create a runtime annotation for a vehicle class and read its value.
 * Run this small example and check the output.
 */
public class vehicle_runtime_annotation {
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
    @interface Info { String value(); }
    @Info("Vehicle")
    static class Item { }
    public static void main(String[] args) {
        // Reflection reads the annotation stored on the class.
        Info info = Item.class.getAnnotation(Info.class);
        System.out.println(info.value());
    }
}
