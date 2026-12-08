package com.mypractice;

import java.util.Arrays;

public class FindLargest {
	
	
	//Appraoch - 01
	
//	public static int findLargest(int arr[]) {
//		int largest = Integer.MIN_VALUE;
//		
//		
//		for(int i = 0; i < arr.length; i++) {
//			if (largest < arr[i]) {
//				largest = arr[i];
//			}
//		}
//		
//		return largest;
//	}
	
	//Appraoch - 01
	
	public static int findLargest(int arr[]) {
		Arrays.sort(arr);
		
		
		return arr[arr.length - 1];
	}
	
	
	public static void main(String[] args) {
		int[] arr = {10, 50, 30, 90, 20};
		
		System.out.println(findLargest(arr));
		
	}
}
