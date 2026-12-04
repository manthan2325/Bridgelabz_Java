/*
Problem 43 - Stack and Queue Level 1
Write a program to find the starting petrol pump for a circular tour using a queue.
Hint => 
1. Define petrol pumps with petrol amount and distance to next.
2. Use a queue to simulate the tour; if petrol insufficient, change start.
3. Print the starting pump index or -1 if not possible.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Queue simulates circular tour; finds valid starting point.

*/ 
import java.util.*;

public class CircularTour {
/* 
 * Multi-line comment:
 * Finds starting petrol pump for circular tour using queue simulation.
 */
    static int findstart(int[] petrol,int[] distance){
        int n = petrol.length;
        int[] net = new int[n];

        int total = 0;
        for(int i=0;i<n;i++){
            net[i] = petrol[i] - distance[i];
            total +=  net[i];
        }
        if(total < 0){
            return -1;
        }
        Queue<Integer> q = new LinkedList<>();
        int balance = 0;
        int i = 0;
        while(q.size() < n){
            balance += net[i];

            q.offer(i);
            while(balance < 0){
                int rem = q.poll();
                balance -= net[rem];
            }
            i = (i + 1)%n;
        }
        return q.peek();

    }
    public static void main(String[] args) {
        // Go through the values one by one.
        int[] petrol = {4,6,7,4};
        int[] distance = {6,5,3,5};

        int start = findstart(petrol,distance);
        if (start == -1) {
            System.out.println("No solution exists");
        } else {
            System.out.println("Starting pump index: " + start);
        }

    }
}
