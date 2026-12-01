package com.mypractice;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class DeserializeDemo {
	public static void main(String[] args) {

		try {
			FileInputStream file = new FileInputStream("C:/Java full stack notes/stuRecord.txt");
			ObjectInputStream obj = new ObjectInputStream(file);

			Student s1 = (Student) obj.readObject();

			obj.close();
			file.close();
			s1.display();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
