package com.tka;

import java.io.Serializable;

public class Student implements Serializable{
	private int stuId;
	private String firstName;
	private String lastName;
	private String clgName;
	private int rollNo;
	private long mobNo;
	private long aadharNo;
	private int age;

	public Student(int stuId, String firstName, String lastName, String clgName, int rollNo, long mobNo, long aadharNo,
			int age) {

		this.stuId = stuId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.clgName = clgName;
		this.rollNo = rollNo;
		this.mobNo = mobNo;
		this.aadharNo = aadharNo;
		this.age = age;
	}

	public int getStuId() {
		return stuId;
	}

	public void setStuId(int stuId) {
		this.stuId = stuId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getClgName() {
		return clgName;
	}

	public void setClgName(String clgName) {
		this.clgName = clgName;
	}

	public int getRollNo() {
		return rollNo;
	}

	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}

	public long getMobNo() {
		return mobNo;
	}

	public void setMobNo(long mobNo) {
		this.mobNo = mobNo;
	}

	public long getAadharNo() {
		return aadharNo;
	}

	public void setAadharNo(long aadharNo) {
		this.aadharNo = aadharNo;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

}
