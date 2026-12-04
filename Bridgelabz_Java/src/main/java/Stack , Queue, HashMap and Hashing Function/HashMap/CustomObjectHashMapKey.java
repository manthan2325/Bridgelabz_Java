/*
Problem 10 - HashMap Level 1
Write a program to use a custom object as a key in a HashMap by overriding equals and hashCode.
Hint => 
1. Define a Student class with id and name, overriding equals() and hashCode() based on id.
2. Use Student objects as keys in a HashMap with String values.
3. Insert and retrieve using equivalent Student instances to show equals/hashCode matter.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Custom key class overrides equals/hashCode so HashMap can locate entries by logical equality; O(1) average.

*/ 

import java.util.HashMap;
import java.util.Objects;

public class CustomObjectHashMapKey {
    /* 
     * Multi-line comment:
     * When a custom object is used as a HashMap key, equals() and hashCode() must be overridden.
     * hashCode() determines the bucket; equals() confirms key equality within the bucket.
     * Without these, two logically equal objects would be treated as different keys.
     */
    static class Student {
        int id;
        String name;
        Student(int id, String name) { this.id = id; this.name = name; }
        @Override public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Student)) return false;
            Student s = (Student) o;
            return id == s.id;
        }
        @Override public int hashCode() { return Objects.hash(id); }
    }
    public static void main(String[] args) {
        // Store each value with its matching key.
        HashMap<Student, String> map = new HashMap<>();
        map.put(new Student(1, "Manthan"), "Java");
        System.out.println("Lookup by equal student: " + map.get(new Student(1, "Someone")));
    }
}
