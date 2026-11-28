package com.tka.throwKeyword;

public class Main {
	public static void main(String[] args) {
		int age = 16;
		
		if (age < 18) {
//			throw new ArithmeticException("Not eligible for vote");//We can throw both predefined and custom exception objects.
			throw new DivideByZeroException("Not eligible for vote");//custom exception
		}
		
		System.out.println("Eligible for vote");
	}
}
