package com.methods;

import java.util.Arrays;

public class Main {
	public static void main(String[] args) {

//		// 1.Arrays.toString()
//		int[] arr = {50, 40, 30, 20, 10};
//
//		System.out.println(Arrays.toString(arr));
//
//		// 2.Arrays.sort(array);
//
//		Arrays.sort(arr);
//		
//		System.out.println(Arrays.toString(arr));
//		
//		
//		//String sorting
//		String[] names = {"Rahul", "Ananta", "Amit", "Priya"};
//
//		Arrays.sort(names);
//
//		System.out.println(Arrays.toString(names));
//		
//		//Sortig in desecending order
//		Integer[] arr2 = {10, 50, 20, 40, 30};
//
//		Arrays.sort(arr2, java.util.Collections.reverseOrder());
//
//		System.out.println(Arrays.toString(arr2));
//		
//		//3.Arrays.sort(array, fromIndex, toIndex);
//		int[] arr1 = {50, 40, 30, 20, 10};
//		Arrays.sort(arr1, 1, 4);
//		System.out.println(Arrays.toString(arr1));
//		
//		
//		//4.Arrays.binarySearch(array, key);
//		int[] arr3 = {10, 20, 30, 40, 50};
//
//		int index = Arrays.binarySearch(arr3, 30);
//
//		System.out.println(index);
//		
//		
//		//5.Arrays.fill(array, value);
//		int[] arr4 = new int[5];
//
//		Arrays.fill(arr4, 100);
//
//		System.out.println(Arrays.toString(arr4));
//		
//		
//		//Fill a specific range
//		Arrays.fill(arr4, 1, 4, 99);
//
//		System.out.println(Arrays.toString(arr4));

		// 6.Arrays.copyOf(originalArray, newLength);// Copies an array with a specified
		// length.
//		int[] arr = {10, 20, 30, 40};
//
//		int[] copy = Arrays.copyOf(arr, 4);
//
//		System.out.println(Arrays.toString(copy));

		// What if the new length is greater?
//		int[] arr = {10, 20, 30};
//
//		int[] copy = Arrays.copyOf(arr, 5);
//
//		System.out.println(Arrays.toString(copy));

		// 7.Arrays.copyOfRange(array, fromIndex, toIndex);// Copies a specified range.
//		int[] arr = {10, 20, 30, 40, 50};
//
//		int[] copy = Arrays.copyOfRange(arr, 1, 4);
//
//		System.out.println(Arrays.toString(copy));

		// 8.Arrays.equals();Compares two arrays element by element.
//		int[] a = {10, 20, 30};
//		int[] b = {10, 20, 30};
//
//		System.out.println(Arrays.equals(a, b));

		// 9.Arrays.deepEquals()
//		int[][] a = { { 10, 20 }, { 30, 40 } };
//
//		int[][] b = { { 10, 20 }, { 30, 40 } };
		
//		System.out.println(Arrays.deepEquals(a, b));
		
		//10.Arrays.compare()
		int[] a = {10, 20, 30};
		int[] b = {10, 20, 40};

		System.out.println(Arrays.compare(a, b));

		

	}
}
