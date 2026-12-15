package com.tka;

public class Main {

	public static void main(String[] args) {

		StudentRepo stu = new StudentRepo();
		
		stu.testConnection();

		// create
		 stu.createStudent(new Student(4, "Adi", "GHRO"));

		// Update
		// stu.updateStudent(new Student(2, "Aman", null), 2);

		
		//Delete by ID
		//stu.deleteStudent(2);

		
		//Get Student by ID
		// stu.getStudentById(2);
		
		
		
		//Get All student
		//stu.getAllStudents();
	}
}
