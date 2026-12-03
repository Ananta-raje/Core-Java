package com.tka;

public class Doctor extends Person {
	private String specialization;

	public Doctor(String name, int age, String specialization) {
		super(name, age);
		this.specialization = specialization;
		// TODO Auto-generated constructor stub
	}

	@Override
	public void displayDetails() {
		System.out.println("------------- Doctor Details ------------");
		super.displayDetails();
		System.out.println("Specialization: " + specialization);
	}

}
