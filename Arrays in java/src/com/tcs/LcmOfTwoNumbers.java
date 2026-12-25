package com.tcs;

import java.util.Scanner;

//: The smallest common multiple of two numbers is called LCM.
//GCD × LCM = First Number × Second Number
public class LcmOfTwoNumbers {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the numbers: ");

		int a = sc.nextInt(), b = sc.nextInt();
		int gcd = 1;

		int x = a, y = b;

		for (int i = 1; i <= a && i <= y; i++) {

			if (a % i == 0 && b % i == 0) {
				gcd = i;
			}
		}

		int lcm = (x * y) / gcd;

		System.out.println("The LCM of a number is : " + lcm);

	}
}
