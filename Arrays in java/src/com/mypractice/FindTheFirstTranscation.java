package com.mypractice;

public class FindTheFirstTranscation {
//Imagine you are developing a banking application. The application stores the amounts of customer transactions in an integer array.
//
//The bank wants to identify the first transaction amount that exceeds a specified transaction limit.
//
//Write a Java method that accepts:
//- An integer array containing transaction amounts.
//- An integer representing the transaction limit.
//Return the first transaction amount greater than the limit. If no transaction exceeds the limit, return -1
	public static int findFirstTransactionLimit(int arr[], int limit) {

		for (int i = 0; i < arr.length; i++) {
			if (limit < arr[i]) {

				return arr[i];

			}
		}
		return -1;
	}

	public static void main(String[] args) {

		int[] transactions = { 500, 1200, 800, 2000 };
		int limit = 1000;

		System.out.println(findFirstTransactionLimit(transactions, limit));
	}
}
