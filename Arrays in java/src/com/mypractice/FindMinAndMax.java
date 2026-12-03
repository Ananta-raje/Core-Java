package com.mypractice;

public class FindMinAndMax {
	
	public static void findMinAndMax(int arr[]) {
		 int max = arr[0];
		 int min = arr[0];
		 
		 
		 for(int i = 1; i < arr.length; i++) {
			 
			 if (arr[i] > max) {
				max = arr[i];
			}
			 
			 if (arr[i] < min) {
				min = arr[i];
			}
			 
		 }
		 System.out.println("Max element is: "+ max);
		 System.out.println("Min element is: "+ min);
		 
	}
	public static void main(String[] args) {
		int[] arr = {45, 12, 89, 23, 67, 5};
		findMinAndMax(arr);
		
		
	}
}
