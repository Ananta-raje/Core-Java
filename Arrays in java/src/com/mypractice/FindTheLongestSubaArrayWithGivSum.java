package com.mypractice;

public class FindTheLongestSubaArrayWithGivSum {
	
	public static int findLength(int arr[], int k) {
		
		int maxLength = 0;
		
		for(int  i = 0; i < arr.length; i++) {
			
			int sum = 0;
			for(int j = i; j < arr.length; j++) {
				sum += arr[j];
				
				if (sum == k) {
					int length = j - i +  1;
					
					maxLength = Math.max(maxLength, length);
				}
			}
			
			
			
			
		}
		return maxLength;
	}

	public static void main(String[] args) {
		int[] arr = { 10, 5, 2, 7, 1, 9 };
		
		
		int  k= 15;

		System.out.println(findLength(arr, k));
	}
}
