package com.practice;

public class CountUppercaseLettersinaSupportMessage {

	public static int countUppercase(String msg) {
		int count = 0;
		for(int i = 0; i < msg.length(); i++) {
			char ch = msg.charAt(i);
			if (Character.isUpperCase(ch)) {
				count++;
			}
		}
		
		return count;
	}

	public static void main(String[] args) {
		String msg = "HELLO Java 2026";

		System.out.println(countUppercase(msg));
	}
}
