package com.tcs;

import java.util.Scanner;

public class LargestOfThreeNumbers {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter three numbers: ");
		
		int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
		
		int largest = Math.max(a, Math.max(b, c));
		
		System.out.println("The largest element is: "+ largest);
		

	}
}
