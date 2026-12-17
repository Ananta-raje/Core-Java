package com.tcs;

import java.util.Scanner;

public class ToggletheCase {

	public static String toggleCase(String s) {

		StringBuilder sb = new StringBuilder();

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (Character.isUpperCase(ch)) {
				sb.append(Character.toLowerCase(ch));
			} else if (Character.isLowerCase(ch)) {
				sb.append(Character.toUpperCase(ch));
			} else {
				sb.append(ch);
			}

		}

		return sb.toString();
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter input String: ");
		String input = sc.next();
		
		//String input = "Java Developer";

		System.out.println(toggleCase(input));

	}
}
