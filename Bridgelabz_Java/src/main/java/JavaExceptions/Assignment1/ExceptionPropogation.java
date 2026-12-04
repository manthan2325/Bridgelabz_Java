/*
 * Problem: Demonstrate how Exception Propogation can be handled with Java exceptions.
 * Run the example and check its output.
 */

package JavaExceptions.Assignment1;

import java.io.*;


public class ExceptionPropogation {
    static void method1() {
        int result = 10 / 0;
        System.out.println(result);
    }

    static void method2() {
        method1();
    }

    public static void main(String[] args) {
        // Handle the error and show what happened.
        try {
            method2();

        } catch (ArithmeticException e) {
            System.out.println("Handled exception in main");
        }
    }
}