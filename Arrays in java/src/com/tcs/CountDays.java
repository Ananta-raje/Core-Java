package com.tcs;

public class CountDays {

	public static int countDays(int arr[]) {
		int count = 1;
		int max = arr[0];

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] > max) {
				count++;
				max = arr[i];
			}

		}
		return count;
	}

	public static void main(String[] args) {
		int arr[] = { 3, 5, 7, 9 };

		System.out.println(countDays(arr));
	}
}
