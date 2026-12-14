package com.tcs;

public class CountWord {

	public static int countWords(String s) {
		
		
		if (s.isEmpty() || s.isBlank()) {
			return 0;
		}

		String[] words = s.trim().split("\\s+");
		return words.length;
	}

	public static void main(String[] args) {
		String s = "Java   is   easy";
		System.out.println(countWords(s));
	}
}
