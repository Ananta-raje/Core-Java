package com.tcs;

public class SecondLargestDistinctElement {

	public static void secondLargest(int[] arr) {

		int largest = Integer.MIN_VALUE;
		int secLargest = Integer.MIN_VALUE;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > largest ) {
				secLargest = largest;
				largest = arr[i];
			}else if (arr[i] < largest && arr[i] > secLargest) {
				secLargest = arr[i];
			}
		}

		if (secLargest == Integer.MIN_VALUE) {
			System.out.println("Not possible");
		} else {
			System.out.println("Second largest : "+ secLargest);
		}
	}

	public static void main(String[] args) {

		int arr[] = { 10, 10, 10, 10, 10 };

		secondLargest(arr);
	}
}
