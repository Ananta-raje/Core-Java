package com.code;

import java.util.Arrays;
import java.util.Scanner;

public class Mock7 {

	public static int countVowels(String s1) {

		int countVowels = 0;

		for (int i = 0; i < s1.length(); i++) {
			char ch = s1.charAt(i);
			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				countVowels++;
			}
		}

		return countVowels;
	}

	public static int countCon(String s1) {

		int countCon = 0;

		for (int i = 0; i < s1.length(); i++) {
			char ch = s1.charAt(i);
			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == '@' || ch == '.'
					|| Character.isDigit(ch)) {
				continue;
			}
			countCon++;
		}

		return countCon;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter email1 name : ");
		String s1 = sc.next();
		int result = countVowels(s1) * countCon(s1);

		System.out.print("Enter email2 name : ");
		String s2 = sc.next();
		int result2 = countVowels(s2) * countCon(s2);

		System.out.print("Enter email3 name : ");
		String s3 = sc.next();
		int result3 = countVowels(s3) * countCon(s3);

		int[] arr = new int[3];

		arr[0] = result;
		arr[1] = result2;
		arr[2] = result3;

		System.out.println(Arrays.toString(arr));

	}
}
