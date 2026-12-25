package com.demo;

import java.util.ArrayList;

import java.util.Collections;

import java.util.List;

public class MainClass {
	public static void main(String[] args) {

		List<Student> list = new ArrayList<>();
		list.add(new Student("Annata", 87));
		list.add(new Student("Raju", 33));
		list.add(new Student("Rahul", 99));

		Collections.sort(list);

		for (Student s : list) {
			System.out.println(s.name + " " + s.marks);
		}

//		List<Integer> list2 = new ArrayList<>();
//		list2.add(10);
//		list2.add(89);
//		list2.add(43);
//
//		Collections.sort(list2);
//		//Arrays.sort(list2);//error --> Not for collection 
//		
//
//		System.out.println(list2);
	}
}

class Student implements Comparable<Student> {
	int marks;
	String name;

	public Student(String name, int marks) {
		this.marks = marks;
		this.name = name;
	}

	@Override
	public int compareTo(Student o) {
		return this.marks - o.marks;
	}

}
