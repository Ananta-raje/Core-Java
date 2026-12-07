package com.practice;

public class StringCompression {

	public static String compressedString(String s) {
		StringBuilder sb = new StringBuilder();

		int i = 0;

		int count = 1;

		for (int j = i + 1; j < s.length(); j++) {
			if (s.charAt(i) == s.charAt(j)) {
				count++;
			} else {
				sb.append(s.charAt(i));
				sb.append(count);
				i = j;
				
				count = 1;
			}
		}
		
		//for last character
		sb.append(s.charAt(i));
	    sb.append(count);


		String str = sb.toString();
		return str;

	}

	public static void main(String[] args) {
		String s = "aaabbcccccc";

		System.out.println(compressedString(s));
	}
}
