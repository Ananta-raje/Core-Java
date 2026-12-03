package com.tka;

public class Patient extends Person {

	private String disease;

	public Patient(String name, int age, String disease) {
		super(name, age);

		this.disease = disease;
	}

	@Override
	public void displayDetails() {
		System.out.println("----------- Patient details --------");
		super.displayDetails();
		
		System.out.println("Disease :"+ disease );
		
		if (age > 60) {
			System.out.println("Senior citizen");
		}
	}
}
