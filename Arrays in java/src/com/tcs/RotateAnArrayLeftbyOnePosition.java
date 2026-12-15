package com.tcs;

import java.util.Arrays;

public class RotateAnArrayLeftbyOnePosition {
//A store maintains its daily product quantities in an integer array. At the beginning of a new day, the inventory system must move the first product quantity to the last position, shifting all other elements one position to the left.
//
//Write a Java program to perform this operation.

	public static int[] rotateByOnePosition(int[] arr, int n) {

		int temp = arr[0];
		
		for (int i = 0; i < n - 1; i++) {

			arr[i] = arr[i + 1];

		}

		arr[n - 1] = temp;
		return arr;
	}
	

	public static void main(String[] args) {
		int arr[] = {5, 8, 2, 9};

		int n = arr.length;

		System.out.println(Arrays.toString(rotateByOnePosition(arr, n)));
	}
}
