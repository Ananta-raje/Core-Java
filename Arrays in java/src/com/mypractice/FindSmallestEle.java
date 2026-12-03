package com.mypractice;

public class FindSmallestEle {
	
	public static int findSmallest(int arr[]) {
		int smallest = Integer.MAX_VALUE;
		
		
		for(int i = 0; i < arr.length; i++) {
			if (smallest > arr[i]) {
				smallest = arr[i];
			}
		}
		
		return smallest;
	}
public static void main(String[] args) {
	int[] arr = {-10, -50, -30, -90, -20};
	
	System.out.println(findSmallest(arr));
}
}
