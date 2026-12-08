package com.mypractice;

import java.util.Arrays;

public class SwapElements {

	// Using third variable;
//	public static int[] swap(int[] arr) {
//
//		int temp = arr[0];
//		arr[0] = arr[arr.length - 1];
//		arr[arr.length - 1] = temp;
//
//		return arr;
//	}
	
	
	//Without using third variable
	public static int[] swap(int[] arr) {

		
		arr[0] = arr[arr.length - 1] + arr[0];
		arr[arr.length - 1] = arr[0] - arr[arr.length - 1];
		arr[0] = arr[0] - arr[arr.length - 1];

		return arr;
	}

	public static void main(String[] args) {
		int arr[] = { 10, 20, 30, 40, 50 };

		System.out.println(Arrays.toString(swap(arr)));
	}
}
