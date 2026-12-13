package com.generics;

public class Demo3 {
	
//	public static Object getValue(Object v) {
//		return v;
//	}
	
	//Generic method -- Avoid Runtime exceptiom 
	public static <T> T getValue(T v) {
		return v;
	}
	
	
	//with two parameter
	public static <T, U> void printPair(T first, U last) {
		System.out.println(first + " " + last);
	}
	public static void main(String[] args) {
//		Integer y = (Integer) getValue("Hello"); //throw exception
//		System.out.println(y);
		
//		Integer y = getValue(23);
//		System.out.println(y);
		
//		printPair(11, 12);//with single type of data
		printPair("avvv", 11);//with multiple type of data
	}
}


