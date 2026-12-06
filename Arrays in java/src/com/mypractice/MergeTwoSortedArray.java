package com.mypractice;

import java.util.Arrays;

public class MergeTwoSortedArray {

	public static int[] mergeArray(int arr1[], int arr2[]) {
		int result[] = new int[arr1.length + arr2.length];

		int index = 0;
		for (int i = 0; i < arr1.length; i++) {
			result[index] = arr1[i];
			index++;
		}

		for (int i = 0; i < arr2.length; i++) {
			result[index] = arr2[i];
			index++;
		}

		Arrays.sort(result);
		return result;
	}

	public static void main(String[] args) {
		int[] arr1 = { 1, 3, 5, 7 };
		int[] arr2 = { 2, 4, 6, 8 };

		System.out.println(Arrays.toString(mergeArray(arr1, arr2)));

	}
}
