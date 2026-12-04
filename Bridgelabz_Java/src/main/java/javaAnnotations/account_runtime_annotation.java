/*
 * Problem: Create a runtime annotation for a account class and read its value.
 * Run this small example and check the output.
 */
public class account_runtime_annotation {
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
    @interface Info { String value(); }
    @Info("Account")
    static class Item { }
    public static void main(String[] args) {
        // Reflection reads the annotation stored on the class.
        Info info = Item.class.getAnnotation(Info.class);
        System.out.println(info.value());
    }
}
