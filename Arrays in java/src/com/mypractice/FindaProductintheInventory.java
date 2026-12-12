package com.mypractice;

import java.util.Scanner;

public class FindaProductintheInventory {
//	Imagine you are developing an inventory management system for a supermarket.
//	The system stores product ID numbers in an integer array. When a customer requests a product, the application must check whether that product ID exists in the inventory.

	public static boolean isExist(int arr[], int id) {
		for (int i : arr) {
			if (i == id) {
				return true;
			}
		}
		return false;
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int productIds[] = { 100, 1003, 433, 230, 210 };

		System.out.print("Enter your productID: ");
		int searchId = sc.nextInt();

		if (isExist(productIds, searchId)) {
			System.out.println("Product is exist");
		}else {
			System.out.println("Product not found");
		}
	}
}
