package com.code;

import java.util.*;

public class CountsArrays {

	public static int[] countVowels(String s1, String s2, String s3, String s4) {

		int[] result = new int[4];

//		int counts1 = 0;
//		int counts2 = 0;
//		int counts3 = 0;
//		int counts4 = 0;

		for (int i = 0; i < result.length; i++) {

			if (i == 0) {
				for (int j = 0; j < s1.length(); j++) {
					char ch = s1.charAt(j);

					if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
						result[i]++;
					}
				}
			}
			if (i == 1) {
				for (int j = 0; j < s2.length(); j++) {
					char ch = s2.charAt(j);

					if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
						result[i]++;
					}
				}
			}

			if (i == 2) {
				for (int j = 0; j < s3.length(); j++) {
					char ch = s3.charAt(j);

					if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
						result[i]++;
					}
				}
			}

			if (i == 3) {
				for (int j = 0; j < s4.length(); j++) {
					char ch = s4.charAt(j);

					if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
						result[i]++;
					}
				}
			}

		}

//		for(int i = 0; i < result.length; i++) {
//			result[0] = counts1;
//		}
		return result;

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter emails: ");
		String s1 = sc.next();
		String s2 = sc.next();
		String s3 = sc.next();
		String s4 = sc.next();

		System.out.println(Arrays.toString(countVowels(s1, s2, s3, s4)));

	}
}
