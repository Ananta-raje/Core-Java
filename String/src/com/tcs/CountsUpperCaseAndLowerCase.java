package com.tcs;

public class CountsUpperCaseAndLowerCase {
	
	public static void countUppeerCaseAndLowerCase(String s) {
		
		int countUppercase = 0;
		int countLowerCase = 0;
		
		for(int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			
			if (Character.isUpperCase(ch)) {
				countUppercase++;
			}else if (Character.isLowerCase(ch)) {
				countLowerCase++;
			}
		}
		
		System.out.println("Uppercase: " + countUppercase);
		System.out.println("Lowercase: "+ countLowerCase);
	}
	public static void main(String[] args) {
		String name = "123@#$";
		countUppeerCaseAndLowerCase(name);
	}
}
