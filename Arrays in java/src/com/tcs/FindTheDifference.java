package com.tcs;

public class FindTheDifference {

	public static int findDiff(int arr[]) {
		int maxEle = Integer.MIN_VALUE;
		int minEle = Integer.MAX_VALUE;

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] > maxEle) {

				maxEle = arr[i];

			}

			if (arr[i] < minEle) {
				minEle = arr[i];
			}

		}

		int diff = maxEle - minEle;
		return diff;

	}

	public static void main(String[] args) {

		int arr[] = { 10, 10, 10, 10 };
		System.out.println(findDiff(arr));
	}
}
