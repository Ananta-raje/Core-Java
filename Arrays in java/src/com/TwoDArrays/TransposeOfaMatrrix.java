package com.TwoDArrays;

import java.util.Arrays;

public class TransposeOfaMatrrix {

	public static int[][] findTranspose(int[][] matrix) {

		int result[][] = new int[matrix[0].length][matrix.length];

		for (int i = 0; i < matrix.length; i++) {

			for (int j = 0; j < matrix[i].length; j++) {
				result[j][i] = matrix[i][j];
			}
		}

		return result;
	}

	public static void main(String[] args) {
		int matrix[][] = { { 1, 2, 3 },
				           { 4, 5, 6 } };
		System.out.println(Arrays.deepToString(findTranspose(matrix)));

	}
}
