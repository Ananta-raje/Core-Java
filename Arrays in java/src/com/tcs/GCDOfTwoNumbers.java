package com.tcs;

import java.util.*;

//GCD (Greatest Common Divisor) is the largest number that divides two or more numbers completely

public class GCDOfTwoNumbers {
	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//
//		System.out.println("Enter numbers: ");
//
//		int a = sc.nextInt(), b = sc.nextInt();
//
		// Euclidean algorithm
//		while (b != 0) {
//			int temp = b;
//			b = a % b;
//			a = temp;
//		}
//
//		System.out.println(a);

		// Brute force appraoch
		int num1 = 12;
		int num2 = 18;

		int gcd = 1;

		for (int i = 1; i <= num1 && i <= num2; i++) {

			if (num1 % i == 0 && num2 % i == 0) {
				gcd = i;
			}
		}

		System.out.println("GCD = " + gcd);

	}
}
