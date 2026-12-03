package com.mypractice;

public class FindLargest {
	
	public static int findLargest(int arr[]) {
		int largest = Integer.MIN_VALUE;
		
		
		for(int i = 0; i < arr.length; i++) {
			if (largest < arr[i]) {
				largest = arr[i];
			}
		}
		
		return largest;
	}
	public static void main(String[] args) {
		int[] arr = {10, 50, 30, 90, 20};
		
		System.out.println(findLargest(arr));
		
	}
}
