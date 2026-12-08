package com.TwoDArrays;

import java.util.Arrays;

public class Demo {
	public static void main(String[] args) {
		int marks[][] = { { 88, 38, 77 }, { 85, 89, 73 }, { 78, 87, 65 } };

		int arr[] = { 78, 87, 83 };

//		System.out.println(Arrays.toString(arr));//for 1 D Arrays
//		
//		System.out.println(Arrays.deepToString(marks));//for 2D Array

		for (int i = 0; i < marks.length; i++) {

			for (int j = 0; j < marks[i].length; j++) {

				if (i == j) {
					System.out.println(marks[i][j] + " ");
				}

			}

			System.out.println();
		}

//		for (int[] i : marks) {
//			System.out.print(i[0]+" ");
//			
//			
//		}
//		

	}
}
