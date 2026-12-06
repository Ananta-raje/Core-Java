package com.mypractice;

public class FindSecondLargestElement {
	
	public static int findSecondLargest(int arr[]) {
		int largest = Integer.MIN_VALUE;
		
		int secLargest = Integer.MIN_VALUE;
		
		for(int i = 0; i < arr.length; i++) {
			if (largest < arr[i]) {
				secLargest = largest;
				largest = arr[i];
			}else if (arr[i] > secLargest && arr[i] != largest) {
				secLargest = arr[i];
			}
		}
		
		
		if (secLargest == Integer.MIN_VALUE) {
			return 0;
		}
		
		return secLargest;
	}
	public static void main(String[] args) {
		
		int arr[] = {12, 35, 1, 10, 34, 1};
		System.out.println("The second largest number is: "+ findSecondLargest(arr));
		
		
	}
}
