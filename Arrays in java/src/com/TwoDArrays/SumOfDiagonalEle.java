package com.TwoDArrays;

public class SumOfDiagonalEle {
	public static void main(String[] args) {
		int[][] arr = { { 10, 20, 30 }, { 40, 50, 60 }, { 70, 80, 90 } };
		int sum = 0;
		for (int i = 0; i < arr.length; i++) {

			sum += arr[i][i];

		}
		System.out.println("The sum of the diagonal elements is: "+sum);
	}
}
