package com.tka;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Serilization {
	public static void main(String[] args) throws IOException {
		Student s = new Student(101, "Ananta", "Rajegore", "TGPCET", 22101, 9529262627L, 123456789876L, 23);

		// create
		FileOutputStream file = new FileOutputStream("C:/Java full stack notes/stuData.txt");

		ObjectOutputStream obj = new ObjectOutputStream(file);

		
		obj.writeObject(s);

		System.out.println("File generated succesfully!!");
		
		
		//update

		obj.close();
		file.close();
	}
}
