package com.downcasting;

public class CoderArmy {
public static void main(String[] args) {
	
	//Downcasting
//	Object obj = "Hello";
//	
//	String s = (String) obj; //Downcasting: Converting a parent class reference back into a child class reference is called Downcasting.
//	
//	System.out.println(s);
	
	
	//We say sometime downcasting is risky
	Object obj1 = 10;//Internally it is autoboxing - convert from int to Integer - primitive to wrapper class
	
	String s1 = (String) obj1;
	
	System.out.println(s1);// It throw ClassCastException Integer can not covert into the String thats why
							// - class java.lang.Integer cannot be cast to class java.lang.String
	//Compile time error are better then runtime error
}
}
