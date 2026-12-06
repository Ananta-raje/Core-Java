package com.mypractice;

public class FindTheEqulibriumIndex {
	
	public static int findEqulibrium(int arr[]) {
		
		int totalSum = 0;
		for(int i = 0; i < arr.length; i++) {
			totalSum += arr[i];
			
		}
		
		
		int leftSum = 0;
		
		for(int i = 0; i < arr.length; i++) {
			int rightSum = totalSum - leftSum - arr[i];
			
			if (leftSum == rightSum) {
				System.out.println("Index is " + i +" And value is "+ arr[i]);
				return i;
			}
			
			leftSum += arr[i];
		}
		
		return -1;
	}
	public static void main(String[] args) {
		int arr[] = {1, 3, 5, 2, 2};
		
		System.out.println(findEqulibrium(arr));
	}
}
