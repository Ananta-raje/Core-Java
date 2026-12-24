package com.tcs;

public class SumOfDigits {
	public static void main(String[] args) {

		int n = 153;

		int sum = 0;
		while (n != 0) {
			sum += n % 10;

			n /= 10;
		}

		System.out.println(sum);
	}
}
