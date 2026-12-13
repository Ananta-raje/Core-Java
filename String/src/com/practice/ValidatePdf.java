package com.practice;

public class ValidatePdf {

	public static boolean validatePdf(String s) {
		String s2 = s.toLowerCase();

		for (int i = 0; i < s2.length(); i++) {
			if (s2.endsWith(".pdf")) {
				return true;
			}
		}
		return false;

	}

	public static void main(String[] args) {
		String input = "resume.pdf";

		System.out.println(validatePdf(input));
	}
}
