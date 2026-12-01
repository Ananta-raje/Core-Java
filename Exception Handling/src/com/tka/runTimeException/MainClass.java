package com.tka.runTimeException;

public class MainClass {
	public static void main(String[] args) {
		int a = 10;
		int b = 0;

		try {
			int result = a / b;
			System.out.println(result);
		} catch (Exception e) {
			System.out.println(e);
		}
		
	}
}
