package com.TwoDArrays;

import java.util.Arrays;

public class SearchAnElementsInMatrix {

	public static int[] searchEle(int[][] arr1, int num) {

		for (int i = 0; i < arr1.length; i++) {
			for (int j = 0; j < arr1[i].length; j++) {
				if (arr1[i][j] == num) {
					return new int[] { i, j };
				}
			}
		}

		return new int[] { -1, -1 };
	}

	public static void main(String[] args) {
		int[][] arr1 = { { 10, 20, 30 }, { 40, 50, 60 }, { 70, 80, 90 } };
		int num = 60;

		System.out.println(Arrays.toString(searchEle(arr1, num)));
	}
}
