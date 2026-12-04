/*
Problem 17 - Java Control Flow Level 1
Write a program to calculate an employee's total salary with a bonus if their years of service are 5 or more.
Hint => 
1. Take integer inputs for salary (sal), bonus percentage (bonus), and years of service (service_years).
2. If service_years >= 5, compute the bonus as (bonus * sal) / 100 and add it to sal.
3. Print the updated salary (to System.err) if eligible, otherwise print the base salary.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Uses an if-else statement on service years to conditionally compute and add a percentage bonus to the employee's salary.

*/
import java.util.*;


public class EmployeeBonus {
    /*
     * Main method to read employee salary details and apply a service-based bonus.
     */
    public static void main(String[] args) {
        // Read the input before working out the answer.
        Scanner sc = new Scanner(System.in);
        int sal = sc.nextInt();
        int bonus = sc.nextInt();
        int service_years = sc.nextInt();
        /*
         * Apply bonus if service years are at least 5; otherwise output original salary.
         */
        if(service_years >= 5){
            int a = (bonus * sal) / 100;
            int b = a + sal;
            System.err.println("Salary  is:" + b);
        }else{
            System.out.println("Salary is:" + sal);
        }
        sc.close();
    }
}
