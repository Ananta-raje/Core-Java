package com.tka;

import java.util.Arrays;

public class RemoveDuplicates {

	public static int[] removeDuplicates(int num[]) {

		Arrays.sort(num);
		
		int result[] = new int[num.length];
		
		int j = 0;
		
		result[j++] = num[0];
		
		for(int i = 1; i < num.length; i++) {
			if (num[i] != num[i - 1]) {
				result[j++] = num[i];
			}
		}
		
		return Arrays.copyOf(result, j);
	}

	public static void main(String[] args) {

		int num[] = { 3, 5, 2, 3, 7, 8 };

		System.out.println(Arrays.toString(removeDuplicates(num)));
	}
}