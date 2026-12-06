package com.mypractice;

import java.util.Arrays;

public class FindCommonElementsinTwoArrays {
	
	public static int [] findCommonElements( int arr1[], int arr2[]) {
		int result[] = new int[arr1.length];
		
		int j = 0;
		
		for(int i = 0; i < arr1.length; i++) {
			for(int k = 0; k < arr2.length; k++) {
				if (arr1[i] == arr2[k]) {
					result[j] = arr1[i];
					j++;
				}
			}
		}
		
		return Arrays.copyOf(result, j);
	}
 	
	public static void main(String[] args) {
		int[] arr1 = { 1, 2, 3, 4, 5 };
		int[] arr2 = { 3, 4, 5, 6, 7 };

		System.out.println(Arrays.toString(findCommonElements(arr1, arr2)));
	}

}
