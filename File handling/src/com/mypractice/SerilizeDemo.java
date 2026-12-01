package com.mypractice;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class SerilizeDemo {

	public static void main(String[] args) {
		Student s1 = new Student(101, "Ananta", 80);

		try {
			FileOutputStream file = new FileOutputStream("C:/Java full stack notes/stuRecord.txt");
			ObjectOutputStream obj = new ObjectOutputStream(file);

			obj.writeObject(s1);
			
			obj.close();
			file.close();
			
			System.out.println("Serilization successful");

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
