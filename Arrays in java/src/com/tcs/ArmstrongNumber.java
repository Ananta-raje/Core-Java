package com.tcs;

public class ArmstrongNumber {

	public static boolean checkArmstrong(int n) {

		int temp = n;
		int sum = 0;
		while (n != 0) {
			int lastDigit = n % 10;
			sum += lastDigit * lastDigit * lastDigit;

			n /= 10;
		}

		if (temp == sum) {
			return true;
		}

		return false;
	}

	public static void main(String[] args) {

		int number = 153;
		System.out.println(checkArmstrong(number));

	}
}
