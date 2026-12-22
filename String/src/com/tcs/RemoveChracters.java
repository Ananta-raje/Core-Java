package com.tcs;

public class RemoveChracters {

	public static String removeCharacters(String a, String b) {

		StringBuilder sb = new StringBuilder();
		int j = 0;
		for (int i = 0; i < a.length(); i++) {

			if (a.charAt(i) == b.charAt(j)) {
				continue;
			}
			sb.append(a.charAt(i));

		}

		return sb.toString();

	}

	public static void main(String[] args) {
		String s1 = "tiger";
		String s2 = "ti";

		System.out.println(removeCharacters(s1, s2));
	}
}
