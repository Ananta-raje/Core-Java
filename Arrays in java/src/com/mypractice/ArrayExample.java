package com.mypractice;

public class ArrayExample {
	public static void main(String[] args) {
		
		//Creating of an array
		int marks[] = {89, 76, 58, 93, 35};
		
		// Accessing array elements
        System.out.println("First Student: " + marks[0]);

        System.out.println("Third Student: " + marks[2]);
        
        //Modifying an array element	
        marks[2] = 60;
        System.out.println("Updated marks of Third student:" + marks[2]);
        
        //Finding length
        
        System.out.println("Length of an array: "+ marks.length);
	}
}
