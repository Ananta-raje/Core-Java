package com.tcs;

public class CheckAnagrams {

	public static boolean isAnagram(String s1, String s2) {
		int[] freq = new int[26];
		
		
		String s3 = s1.toLowerCase();
		String s4 = s2.toLowerCase();
		
		
		
		if (s3.length() != s4.length()) {
			return false;
		}

		for (int i = 0; i < s3.length(); i++) {
			char ch = s3.charAt(i);

			freq[ch - 'a']++;
		}

		for (int i = 0; i < s4.length(); i++) {
			char ch = s4.charAt(i);

			freq[ch - 'a']--;
		}

		for (int i = 0; i < freq.length; i++) {
			if (freq[i] != 0) {
				return false;
			}
		}

		return true;
	}

	public static void main(String[] args) {
		String str1 = "Race";
		String str2 = "Care";

		boolean checkAngram = isAnagram(str1, str2);

		if (checkAngram) {
			System.out.println("Anagram");
		} else {
			System.out.println("Not anagram");
		}

	}
}
