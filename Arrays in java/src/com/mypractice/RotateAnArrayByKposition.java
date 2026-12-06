package com.mypractice;

import java.util.Arrays;

public class RotateAnArrayByKposition {

	public static int[] rotate(int[] arr, int k) {
		int n = arr.length;
		int result[] = new int[arr.length];

		k = k % n;

		for (int i = 0; i < n; i++) {
			result[(i + k) % n] = arr[i];
		}
		return result;

	}

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5 };

		int k = 2;

		System.out.println(Arrays.toString(rotate(arr, k)));
	}
}
