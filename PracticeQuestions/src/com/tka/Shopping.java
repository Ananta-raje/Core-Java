package com.tka;

import java.util.Scanner;

public class Shopping {

	public static void calculatePrice(int price) {

		System.out.println(price);
	}

	public static int calculatePrice(int price, int quantity) {
		return price * quantity;
	}

	public static void calculatePrice(int price, int quantity, int discount) {
		int finalPrice = (price * quantity) - (price * quantity) / discount;
		System.out.println(finalPrice);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter price: ");

		int price = sc.nextInt();

		System.out.print("Enter quantity: ");

		int quantity = sc.nextInt();

		int totalPrice = calculatePrice(price, quantity);

		if (totalPrice > 10000) {
			int discountedPrice = totalPrice - (totalPrice * 20 / 100);
			System.out.println("Total price after 20% discount is: " + discountedPrice);
		} else if (totalPrice > 5000) {
			int discountedPrice = totalPrice - (totalPrice * 10 / 100);
			System.out.println("Total price after 10% discount is: " + discountedPrice);
		}else {
			System.out.println("Total price is: "+ totalPrice);
		}

	}
}
