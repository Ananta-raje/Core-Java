package com.tcs;
import java.util.Arrays;

public class SortArray {

	public static int[] sortArray(int arr[]) {
		Arrays.sort(arr);
		return arr;
	}

	public static void main(String[] args) {
		int arr[] = { 1, 0, 2, 0, 1, 0, 2 };
		System.out.println(Arrays.toString(sortArray(arr)));
	}
}
