package com.tcs;



public class CountNumber {
	
	
	public static void countNum(int arr[]) {
		
		int countPositive = 0;
		int countNegative = 0;
		int countZero = 0;
		
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > 0) {
				countPositive++;
			}else if (arr[i] < 0) {
				countNegative++;
			}else {
				countZero++;
			}
		}
		
		
		System.out.println("Positive: "+ countPositive);
		System.out.println("Negative: "+ countNegative);
		System.out.println("Zero: "+ countZero);
				
	}
	public static void main(String[] args) {
		
		int[] arr = {0, 0, 0, 0};
		
		countNum(arr);
	}
}
