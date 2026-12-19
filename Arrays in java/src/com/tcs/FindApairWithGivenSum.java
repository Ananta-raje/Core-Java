package com.tcs;

public class FindApairWithGivenSum {

	public static void printPair(int arr[], int target) {
		
		for (int i = 0; i < arr.length - 1; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				int sum = arr[i] + arr[j];
				if (sum == target) {
					System.out.println("Pair found: "+ arr[i] +", " + arr[j]);
					return;
				}
			}
		}
		
		System.out.println("No pair found");
	}

	
	public static void main(String[] args) {
		int[] arr = {1, 3, 5, 7};
		int target = 20;
		printPair(arr, target);
	}
}
