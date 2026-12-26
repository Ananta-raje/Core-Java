package com.tcs;

public class CountSuitableLaptops {

	public static int countSuitableLaptops(int arr[], int hrs) {

		int countLaptops = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] >= hrs) {
				countLaptops++;
			}
		}
		
		return countLaptops;
	}

	public static void main(String[] args) {
		int arr[] = { 2, 5, 8, 3, 6, 4 };

		int hrs = 5;
		System.out.println(countSuitableLaptops(arr, hrs));
	}
}
