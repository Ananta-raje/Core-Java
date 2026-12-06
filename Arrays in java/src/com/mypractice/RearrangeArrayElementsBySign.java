package com.mypractice;

import java.util.Arrays;

public class RearrangeArrayElementsBySign {

	public static int[] rearrangeArray(int arr[]) {

		int result[] = new int[arr.length];
		
		int posIndex = 0;
		int negIndex = 1;

		for (int i = 0; i < arr.length; i++) {
			
			if (arr[i] >= 0) {
				result[posIndex] = arr[i];
				posIndex += 2;
			}else {
				result[negIndex] = arr[i];
				negIndex += 2;
			}
		}

		return result;
	}

	public static void main(String[] args) {
		int arr[] = { 3, 1, -2, -5, 2, -4 };
		System.out.println(Arrays.toString(rearrangeArray(arr)));
	}
}
