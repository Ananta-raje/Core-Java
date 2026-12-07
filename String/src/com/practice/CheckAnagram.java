package com.practice;

import java.util.Arrays;

public class CheckAnagram {

	public static boolean checkAnagrams(String s1, String s2) {

		if (s1.length() != s2.length()) {
			return false;
		}
		char[] str1 = s1.toCharArray();

		char[] str2 = s2.toCharArray();

		Arrays.sort(str1);
		Arrays.sort(str2);

		boolean isAnagram = true;

		for (int i = 0; i < str1.length; i++) {
			if (str1[i] != str2[i]) {
				isAnagram = false;
			}
		}

		return isAnagram;
	}

	public static void main(String[] args) {
		String s1 = "listen";
		String s2 = "silent";

		System.out.println(checkAnagrams(s1, s2));
	}
}
