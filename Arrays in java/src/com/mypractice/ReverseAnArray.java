package com.mypractice;

import java.util.Arrays;

public class ReverseAnArray {

//	public static int[] reverseArrUsingTempArray(int arr[]) {
//		int reverse[] = new int[arr.length];
//		
//		int j = 0;
//		
//		for(int i = arr.length - 1 ; i >= 0; i--) {
//			
//			reverse[j] = arr[i];
//			j++;
//			
//		}
//		
//		return reverse;
//	}
	public static int[] reverseArrUsingTwoPointer(int arr[]) {
		
		
		int left = 0;
		int right = arr.length - 1;
		
		while(left < right) {
			int temp = arr[left];
			
			arr[left] = arr[right];
			
			arr[right] = temp;
			
			left++;
			right--;
		}
		return arr;
	
	}
	
	

	public static void main(String[] args) {
		int[] arr = { 10, 20, 30, 40, 50 };

		//System.out.println(Arrays.toString(reverseArrUsingTempArray(arr)));
		System.out.println(Arrays.toString(reverseArrUsingTwoPointer(arr)));
	}
}
