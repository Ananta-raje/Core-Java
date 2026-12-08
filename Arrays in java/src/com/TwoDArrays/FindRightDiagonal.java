package com.TwoDArrays;

public class FindRightDiagonal {
	public static void main(String[] args) {
		int[][] arr1 = { { 10, 20, 30 }, { 40, 50, 60 }, { 70, 80, 90 } };

		int j = arr1.length - 1;
		for (int i = 0; i < arr1.length; i++) {

			System.out.println(arr1[i][j]);
			j--;

		}
	}
}
