package com.demo;

import java.util.*;

public class MainClass {
	public static void main(String[] args) {

		List<Student> list = new ArrayList<>();

		list.add(new Student("Ananta", 101, 88));
		list.add(new Student("Shena", 102, 70));
		list.add(new Student("Nikhil", 103, 87));

		System.out.println("Before sorting: ");
		for (Student s : list) {
			System.out.println(s.name + " " + s.rollNo + " " + s.marks);
		}

		System.out.println();

		Comparator<Student> c1 = new sortByName();
		Comparator<Student> c2 = new sortByRollNo();
		Comparator<Student> c3 = new sortByMarks();

		System.out.println("After sortByName: ");
		Collections.sort(list, c1);
		for (Student s : list) {
			System.out.println(s.name + " " + s.rollNo + " " + s.marks);
		}

		System.out.println();
		System.out.println("After sortByRollNo: ");
		Collections.sort(list, c2);
		for (Student s : list) {
			System.out.println(s.name + " " + s.rollNo + " " + s.marks);
		}
		System.out.println();
		System.out.println("After sortByMarks: ");
		Collections.sort(list, c3);
		for (Student s : list) {
			System.out.println(s.name + " " + s.rollNo + " " + s.marks);
		}

	}
}

class sortByName implements Comparator<Student> {

	@Override
	public int compare(Student s1, Student s2) {

		return s1.name.compareTo(s2.name);
	}

}

class sortByRollNo implements Comparator<Student> {

	@Override
	public int compare(Student s1, Student s2) {

		return s1.rollNo - s2.rollNo;
	}

}

class sortByMarks implements Comparator<Student> {

	@Override
	public int compare(Student s1, Student s2) {

		return s1.marks - s2.marks;
	}

}

class Student {
	String name;
	int rollNo;
	int marks;

	public Student(String name, int rollNo, int marks) {
		super();
		this.name = name;
		this.rollNo = rollNo;
		this.marks = marks;
	}

}