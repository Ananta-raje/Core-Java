package com.tcs;

import java.util.HashSet;

public class RemoveDuplicates {

	// By using hashset
	public static HashSet<Integer> removeDuplicates(int arr[]) {

		HashSet<Integer> set = new HashSet<>();

		for (int i : arr) {
			set.add(i);
		}

		return set;
	}

	public static void main(String[] args) {
		int arr[] = { 1, 2, 3, 1, 3, 4, 5, 2 };
		System.out.println(removeDuplicates(arr));

	}
}
