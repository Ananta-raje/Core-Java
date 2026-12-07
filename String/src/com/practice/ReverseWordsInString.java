	package com.practice;
	
	public class ReverseWordsInString {
	
		public static String reverseWords(String str) {
			
			String[] str1 = str.split(" ");
			StringBuilder sb = new StringBuilder();
	
			for (int i = str1.length - 1; i >= 0; i--) {
			
				sb.append(" "+str1[i]);
	
			}
		
	
			return sb.toString();
		}
	
		public static void main(String[] args) {
			String str = "Java is easy";
	
			System.out.println(reverseWords(str));
		}
	}
