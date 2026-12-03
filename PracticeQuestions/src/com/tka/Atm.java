package com.tka;

public class Atm {
	private long pin;
	private double balance;

	public Atm(long pin, double balance) {
		
		
		System.out.println("============= ATM MENU ===============");
		System.out.println("--> check pin");
		System.out.println("--> check balance");
		System.out.println("--> withdraw money");
		System.out.println("--> deposite money");
		this.pin = pin;
		this.balance = balance;
	}

	
	public void checkPin() {
		System.out.println(pin);
	}
	
	public void checkBalance() {
		System.out.println(balance);
	}
	
	public void withdrawMoney(int amount) {
		balance -= amount;
		System.out.println("Balance after withdraw money : "+ balance);
	}
	
	public void depositedrawMoney(int amount) {
		balance += amount;
		System.out.println("Balance after deposite money : "+ balance);
	}
}
