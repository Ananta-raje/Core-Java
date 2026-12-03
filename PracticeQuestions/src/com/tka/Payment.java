package com.tka;

public abstract class Payment {
	abstract void makePayment(double amount);
}

class UPIPayment extends Payment {

	@Override
	void makePayment(double amount) {
		if (amount <= 0) {
			System.out.println("Amount must be grater then zero");
		} else if (amount > 50000) {
			System.out.println("Transaction limit");
		} else {
			System.out.println("Payment through UPI : " + amount);
		}

	}

}

class CardPayment extends Payment {

	@Override
	void makePayment(double amount) {
		if (amount <= 0) {
			System.out.println("Amount must be grater then zero");
		} else if (amount > 50000) {
			System.out.println("Transaction limit");
		} else {
			System.out.println("Payment through CARD : " + amount);
		}

	}

}

class NetBankingPayment extends Payment {

	@Override
	void makePayment(double amount) {
		if (amount <= 0) {
			System.out.println("Amount must be grater then zero");
		} else if (amount > 50000) {
			System.out.println("Transaction limit");
		} else {
			System.out.println("Payment through NetBanking : " + amount);
		}

	}

}