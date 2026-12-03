package com.tka;

public class Employee {
	private String empName;
	private double salary;
	
	

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public void calculateSalary() {
		System.out.println(salary);
	}
}

class Manager extends Employee {

	public void calculateSalary() {
		System.out.println("Manager salary is: " + getSalary());
	}
}

class Tester extends Employee {
	
	public void calculateSalary() {
		System.out.println("Tester salary is: " + getSalary());
	}
}

class Developer extends Employee {
	public void calculateSalary() {
		System.out.println("Developer salary is: " + getSalary());
	}
}