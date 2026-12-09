package com.practice;

public class CustomerNameValidation {

	public static int countCharacter(String s) {

		String s1 = s.trim();
		int count = 0;

		for (int i = 0; i < s1.length(); i++) {
			if (Character.isWhitespace(s1.charAt(i))) {
				continue;
			}
			count++;

		}
		return count;
	}

	public static void main(String[] args) {
		// You are developing a registration system. When a customer enters their full
		// name, the application needs to count how many characters are present in the
		// name, excluding spaces.
		// Your task is to calculate the total number of characters without counting
		// spaces.

		String s = "Java Developer 123";

		System.out.println(countCharacter(s));
	}
}
