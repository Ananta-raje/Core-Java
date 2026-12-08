package com.TwoDArrays;

import java.util.Arrays;

public class AddTwoMatrix {
	public static void main(String[] args) {

		int result[][] = new int[3][3];
		int[][] arr1 = { { 10, 20, 30 }, { 40, 50, 60 }, { 70, 80, 90 } };
		int[][] arr2 = { { 10, 20, 30 }, { 40, 50, 60 }, { 70, 80, 90 } };

		
		for(int i = 0; i < result.length; i++) {
			
			for(int j = 0; j < result[i].length; j++) {
				result[i][j] = arr1[i][j] + arr2[i][j];
			}
			
		}
		
		System.out.println(Arrays.deepToString(result));
	}
}
