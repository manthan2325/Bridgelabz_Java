/*
Problem 1 - Java Arrays Level 2
Create a program to find the bonus of 10 employees based on their years of service and compute
the total bonus payout along with total old and new salaries for company Zara.
Hint => 
1. Give a 5% bonus to employees with more than 5 years of service, or 2% otherwise.
2. Create lists to store salary, years of service, bonus, and new salary for 10 employees, plus total variables.
3. Loop 10 times to take valid salary (> 0) and years of service (>= 0); decrement index on invalid input.
4. Loop 10 times to calculate each employee's bonus, new salary, and accumulate totals.
5. Print each employee's details and the total bonus payout, old salary, and new salary.
Name : Manthan Hanchate
Date : 22/09/2026
Approach: Uses ArrayList<Double> collections to store 10 employees' salaries, service years, bonuses, and new salaries.

*/
import java.util.*;
public class BonusAmount
{
    // Read the input before working out the answer.
    /* Main method to read employee data, compute bonuses, and display individual and total payouts */
    public static void main(String[] args)
    {
        Scanner sc= new Scanner(System.in);
        ArrayList<Double>salary=new ArrayList<>();//store salaries
        ArrayList<Double>yearofservice  =new ArrayList<>();
        ArrayList<Double>Bonus=new ArrayList<>();
        ArrayList<Double>newSalary=new ArrayList<>();
        double totalbouns=0.0;
        double totaloldSalary=0.0;
        double totalnewsalary=0.0;

        /* Collect and validate salary and years of service for 10 employees */
        for(int i =0; i <10;i++)
        {
            System.out.print("Enter the salary for the employee "+(i+1)+": ");
            double employeesalary=sc.nextInt();
            System.out.println();
            System.out.println("Enter year of experience for the employee "+(i+1)+ ": ");
            double year=sc.nextInt();
            if(employeesalary<=0 || year<0)
            {
                System.out.println("Invalid Input: Enter the value again.");
                i--;
                continue;
            }
            salary.add(employeesalary);
            yearofservice.add(year);
        }
        /* Compute 5% or 2% bonus, new salary, and accumulate totals for each employee */
        for(int i =0; i <10;i++)
        {
            double employeebonus;
            if(yearofservice.get(i)>5)
            {
                employeebonus=salary.get(i)*0.05;
            }
            else
            {
                employeebonus=salary.get(i)*0.02;
            }
            double newsalaryemployee=salary.get(i)+employeebonus;
            Bonus.add(employeebonus);
            newSalary.add(newsalaryemployee);
            totalbouns+=employeebonus;
            totaloldSalary=+salary.get(i);
            totalnewsalary+=newSalary.get(i);
            System.out.print("Employee "+(i+1)+" | Old salary "+salary.get(i)+ " | Bonus "+Bonus.get(i)+" | newSalary "+ newSalary.get(i)+ " \n");

        }
        /* Display total bonus payout, old salary, and new salary */
        System.out.println("\nTotal Bonus Payout: INR " + totalbouns);
        System.out.println("Total Old Salary: INR " + totaloldSalary);
        System.out.println("Total New Salary: INR " + totalnewsalary);
        sc.close();
    }
}