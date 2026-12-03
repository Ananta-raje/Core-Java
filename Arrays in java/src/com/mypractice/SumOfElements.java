package com.mypractice;

public class SumOfElements {
	public static void main(String[] args) {
    int nums[] = {1, 2, 3, 4, 5};
    int sum = 0;
    
    for (int i : nums) {
		sum += i;
	}
    System.out.println("Sum of elements is: "+ sum);
    
    //Time Complexity: O(n)
    //Auxiliary Space Complexity: O(1).  We only use one extra variable, sum, regardless of the array size.


	}
}
