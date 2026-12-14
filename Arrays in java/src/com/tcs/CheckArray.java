package com.tcs;

import java.util.Arrays;

public class CheckArray {

	public static boolean checkSorted(int arr[]) {

		int[] copy = Arrays.copyOf(arr, arr.length);
		Arrays.sort(copy);

		return Arrays.equals(arr, copy);

	}

	public static void main(String[] args) {
		int arr[] = {5, 10, 8, 20};
		if (checkSorted(arr)) {
			System.out.println("Array is sorted");
		}else {
			System.out.println("Arrays is not sorted");
		}
		
		
	}
}
