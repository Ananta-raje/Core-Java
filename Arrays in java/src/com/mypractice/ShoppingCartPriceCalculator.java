package com.mypractice;

public class ShoppingCartPriceCalculator {

	public static int calculateBill(int[] arr) {

		int finalBill = 0;

		for (int i : arr) {
			finalBill += i;
		}
		return finalBill;
	}

	public static void main(String[] args) {
		// You are developing a shopping application. A customer purchases multiple
		// products, and the application stores the prices of all purchased products in
		// an integer array.
		int[] arr = { 100, 250, 150, 300 };
		System.out.println(calculateBill(arr));

	}
}
