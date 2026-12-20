package com.tcs;

public class Count {

	public static int count(String s) {

		int countStar = 0;
		int countHash = 0;
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if ('*' == ch) {
				countStar++;
			}

			if ('#' == ch) {
				countHash++;
			}
		}

		int diff = (countStar - countHash);
		return diff;
	}

	public static void main(String[] args) {
		String s = "####*";

		System.out.println(count(s));
	}
}
