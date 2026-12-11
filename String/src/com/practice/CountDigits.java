package com.practice;

public class CountDigits {

	public static int countDigits(String s) {

		int count = 0;
		
		for(int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			
			if (Character.isDigit(ch)) {
				count++;
			}
		}
		
		return count;
	}

	public static void main(String[] args) {
		String id = "TXN2026ABC123";
		System.out.println(countDigits(id));
	}
}
