/*
Problem 47 - Stack and Queue Level 1
Write a program to solve the stock span problem using a stack.
Hint => 
1. Declare an array of daily stock prices.
2. Use a stack to find the previous greater price for each day.
3. Span is distance to previous greater; print all spans.
Name : Manthan Hanchate
Date : 25-09-2026
Approach: Monotonic stack finds previous greater price; O(n) time.

*/ 

import java.util.Arrays;
import java.util.Stack;

class Span{
/* 
 * Multi-line comment:
 * Solves stock span problem using a monotonic stack.
 */
    void Spann(int[] arr,int[] result){
        Stack<Integer> st = new Stack<>();
        
        int n = arr.length;
        for(int i=0;i<n;i++){
            
            while(!st.isEmpty() && arr[st.peek()] < arr[i]){
                st.pop();
            }
            
            if(st.isEmpty()){
                result[i] = i + 1;
            }else{
                result[i] = i - st.peek();
            }
            st.push(i);
        }
    }
}
public class StockSpan
{
	public static void main(String[] args) {
	    // Go through the values one by one.
		int[] prices = {100, 80, 60, 70, 60, 75, 85};
        int[] result = new int[prices.length];
        Span s = new Span();
        s.Spann(prices, result);

        System.out.println("Stock spans: " + Arrays.toString(result));
	}
}
