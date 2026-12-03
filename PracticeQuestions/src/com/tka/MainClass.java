package com.tka;

import java.util.Scanner;

public class MainClass {
	public static void main(String[] args) {
		// 8
//        Atm a1 = new Atm(1234, 20000);
//        a1.checkPin();
//        a1.checkBalance();
//        a1.withdrawMoney(100);
//        a1.depositedrawMoney(200);

		// 9
//		Manager m = new Manager();
//		m.setEmpName("Ananta");
//		m.setSalary(60000);
//
//		m.calculateSalary();
//
//		Tester t = new Tester();
//		t.setEmpName("paras");
//		t.setSalary(33000);
//
//		t.calculateSalary();
//
//		Developer d = new Developer();
//		d.setEmpName("Amit");
//		d.setSalary(45000);
//
//		d.calculateSalary();

		// 10

//		Book b1 = new Book(101, "ABC", "Ananta", false);
//		b1.issueBook();
////		b1.issueBook();
//		
//		b1.returnBook();
//		b1.returnBook();
//		b1.issueBook();
//		b1.returnBook();

		// 11

//		Scanner sc = new Scanner(System.in);
//
//		System.out.println("=============== Payment options ===========");
//		System.out.println("1.UPI");
//		System.out.println("2.Card");
//		System.out.println("3.NetBanking");
//
//		System.out.print("Selects payment option: ");
//		int i = sc.nextInt();
//		if (i <= 0 || i > 3) {
//			System.out.println("Invalid payment option");
//
//		} else {
//			System.out.print("Add Amount:");
//			double amt = sc.nextInt();
//			switch (i) {
//			case 1:
//				Payment p1 = new UPIPayment();
//
//				p1.makePayment(amt);
//
//				break;
//			case 2:
//				Payment p2 = new CardPayment();
//				p2.makePayment(amt);
//
//				break;
//			case 3:
//				Payment p3 = new NetBankingPayment();
//				p3.makePayment(amt);
//
//				break;
//
//			default:
//				break;
//			}
//		}

		// 12 - Vehicle rental booking
//		Vehicle car = new Car("MH1200", "BMW", 1000);
//
//		Vehicle bike = new Bike("MH0001", "Hero", 500);
//
//		// Car
//		double carRent = car.calculateRent(10);
//
//		System.out.println("Car rent is: " + carRent);
//		car.displayDetails();
//
//		// Bike
//		double bikeRent = bike.calculateRent(16);
//
//		System.out.println("Bike rent is: " + bikeRent);
//
//		bike.displayDetails();

		// 13 - Hospital management

//		Person doctor1 = new Doctor("Sneha", 25, "Cardiologist");
//		
//		Person p1 = new Patient("Rahul", 22, "Cardiac arrest");
//		
//		doctor1.displayDetails();
//	    p1.displayDetails();

		Person[] person = new Person[4];

		person[0] = new Doctor("Arjun", 29, "Cardiologist");
		person[1] = new Patient("Rahul", 20, "Heart disease");
		person[2] = new Doctor("Malik", 40, "Neuro surgeon");
		person[3] = new Patient("Om", 27, "Brain dead");
		
		
		for(int i = 0; i < person.length; i++) {
			person[i].displayDetails();
			
		}

	}
}
