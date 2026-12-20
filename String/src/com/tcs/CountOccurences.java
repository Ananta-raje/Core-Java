package com.tcs;

public class CountOccurences {
	public static int countCharacter(String s, char target) {

		int count = 0;
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			
			if (ch == target) {
				count++;
			}
		}
		
		return count;
	}

	public static void main(String[] args) {
		String s = "Hello World";

		char ch = 'l';

		System.out.println(countCharacter(s, ch));
	}
}
