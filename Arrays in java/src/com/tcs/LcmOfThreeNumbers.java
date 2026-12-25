package com.tcs;

import java.util.*;

//: The smallest common multiple of two numbers is called LCM.
//GCD × LCM = First Number × Second Number
public class LcmOfThreeNumbers {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the nnumbers: ");

		int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();

		int x = a, y = b, z = c;

		int gcd = 1;

		for (int i = 1; i <= Math.min(a, Math.min(b, c)); i++) {

			if (a % i == 0 && b % i == 0 && c % i == 0) {
				gcd = i;
			}
		}

		int gcdAB = 1;
		
		for(int i = 1; i <= Math.min(a, b); i++) {
			if (a % i == 0 && b % i == 0) {
				gcdAB = i;
			}
		}
		
		int lcmAB = (a * b)/gcdAB;
		
		int gcdFinal = 1;
		
		for(int i = 1; i <= Math.min(lcmAB, c); i++) {
			if (lcmAB % i == 0 && c % i == 0) {
				gcdFinal = i;
			}
		}
		
		int lcmFinal = (lcmAB * c)/gcdFinal;
		
		System.out.println(lcmFinal);
		
	}
}
