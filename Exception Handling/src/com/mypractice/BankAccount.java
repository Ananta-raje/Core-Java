package com.mypractice;

public class BankAccount {
	private long accountNumber;
	private String accountHolderName;
	private double balance;

	public BankAccount(long accountNumber, String accountHoldername, double balance) {
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHoldername;
		this.balance = balance;
	}

	public String getAccountHolderName() {
		return accountHolderName;
	}

	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}

	// Deposite method
	public void deposit(double amount) {
		if (amount <= 0) {
			throw new IllegalArgumentException("Deposite amount must be grater then zero.");
		}
		balance += amount;
		System.out.println("Amount Depsosited: " + amount);
	}

	// Withdraw method
	public void withdraw(double amount) {
		if (amount <= 0) {
			throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
		}

		if (amount > balance) {
			throw new InsufficientBalanceException("Insufficient balance!" + balance);
		}

		balance -= amount;

		System.out.println("Withdrawal Successful: " + amount);
	}

	public void displayBalance() {
		System.out.println("Account Holder: " + accountHolderName);
		System.out.println("Account Number: " + accountNumber);
		System.out.println("Current Balance: " + balance);
	}

}
