package com.mypractice;

import java.util.Arrays;
import java.util.Scanner;

public class FindMinAndMaxUsingScanner {

	public static void findMinAndMax(int arr[]) {
		int max = arr[0];
		int min = arr[0];

		for (int i = 1; i < arr.length; i++) {

			if (arr[i] > max) {
				max = arr[i];
			}

			if (arr[i] < min) {
				min = arr[i];
			}

		}
		System.out.println("Max element is: " + max);
		System.out.println("Min element is: " + min);

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = new int[5];

		System.out.println("Enter array elements: ");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}

//		System.out.println(" Array elements: " );
//		for (int i = 0; i < arr.length; i++) {
//			System.out.println(arr[i]);
//		}

		System.out.println(Arrays.toString(arr));

		findMinAndMax(arr);

	}
}
