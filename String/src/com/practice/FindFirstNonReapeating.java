package com.practice;

public class FindFirstNonReapeating {
	
	public static Character findFirstCharacter(String str ) {
		char[] ch = str.toCharArray();
		char c = ' ';
		
		for(int i = 0; i < ch.length; i++) {
			boolean isReapeat = false;
			for(int j = i + 1; j < ch.length; j++ ) {
				if (ch[i] == ch[j]) {
					isReapeat = true;
				}
			}
			
			if (!isReapeat) {
				c = ch[i];
				return c;
			}
			
		}
		
		return null;
	}

	public static void main(String[] args) {
		String str = "swiss";
		
		System.out.println(findFirstCharacter(str));

	}
}
