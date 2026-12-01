package com.tka;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Deserilization {
public static void main(String[] args) throws IOException, ClassNotFoundException {
	
	//Read
	
	FileInputStream file = new FileInputStream("C:/Java full stack notes/stuData.txt");
	ObjectInputStream obj = new ObjectInputStream(file);
	
	
	Student s = (Student) obj.readObject();
	
	System.out.println(s.getStuId() + " "+ s.getFirstName()+ " "+ s.getLastName()+ " "+ s.getAadharNo()+ " "+ s.getAge()+ " " + s.getClgName()+ " " + s.getMobNo()+ " " + s.getRollNo());
	
	
	//update
	s.setStuId(111);
	
	System.out.println(s.getStuId() + " "+ s.getFirstName()+ " "+ s.getLastName()+ " "+ s.getAadharNo()+ " "+ s.getAge()+ " " + s.getClgName()+ " " + s.getMobNo()+ " " + s.getRollNo());

	
	obj.close();
	file.close();
}
}
