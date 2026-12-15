package com.tcs;

public class CheckPalindrome {

	public static void checkPalindrome(String s) {

		StringBuilder sb = new StringBuilder();

		String s1 = s.toLowerCase();

		for (int i = 0; i < s.length(); i++) {
			sb.append(s1.charAt(i));
		}

		String s2 = sb.reverse().toString();

		if (s1.equals(s2)) {
			System.out.println("Palindrome");
		} else {
			System.out.println("Not Palindrome");
		}

	}

	
	//Optimized
	public static boolean isPalindrome(String s) {

		s = s.toLowerCase();

		int left = 0;
		int right = s.length() - 1;

		while (left < right) {

			if (s.charAt(left) != s.charAt(right)) {
				return false;
			}

			left++;
			right--;
		}

		return true;
	}

	public static void main(String[] args) {
		String name = "level";

		checkPalindrome(name);

	}
}
