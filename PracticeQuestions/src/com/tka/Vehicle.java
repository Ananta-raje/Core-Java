package com.tka;

public class Vehicle {
	private String vehicleNumber;
	private String brand;
	private double pricePerDay;

	public Vehicle(String vehicleNumber, String brand, double pricePerDay) {

		this.vehicleNumber = vehicleNumber;
		this.brand = brand;
		this.pricePerDay = pricePerDay;
	}

	public double calculateRent(int days) {

		if (days <= 0) {
			System.out.println("Invalid days");
			return 0;
		}

		double totalRent = days * pricePerDay;

		if (days > 15) {
			totalRent = totalRent - (totalRent * 0.20);
		} else if (days > 7) {
			totalRent = totalRent - (totalRent * 0.10);
		}

		return totalRent;
	}

	public void displayDetails() {
		System.out.println("Vehicle no : " + vehicleNumber);
		System.out.println("Vehicle brand : " + brand);
		System.out.println("Vehicle rental price per day: " + pricePerDay);
	}
}

class Car extends Vehicle {

	public Car(String vehicleNumber, String brand, double price) {
		super(vehicleNumber, brand, price);
		// TODO Auto-generated constructor stub
	}

	@Override
	public double calculateRent(int days) {
		System.out.println("--------- Car rental details ----------");
		return super.calculateRent(days);

	}

	@Override
	public void displayDetails() {
		super.displayDetails();
	}
}

class Bike extends Vehicle {

	public Bike(String vehicleNumber, String brand, double price) {
		super(vehicleNumber, brand, price);
		// TODO Auto-generated constructor stub
	}

	@Override
	public double calculateRent(int days) {
		System.out.println("------------- Bike rental details --------------");
		return super.calculateRent(days);
	}

	@Override
	public void displayDetails() {
		super.displayDetails();
	}

}
