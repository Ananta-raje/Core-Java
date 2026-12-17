package com.tka;

public class Student {
	private int stuId;
	private long rollNo;
	private String name;
	private String clgName;
	private int age;

	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Student(int stuId, long rollNo, String name, String clgName, int age) {

		this.stuId = stuId;
		this.rollNo = rollNo;
		this.name = name;
		this.clgName = clgName;
		this.age = age;
	}

	public int getStuId() {
		return stuId;
	}

	public void setStuId(int stuId) {
		this.stuId = stuId;
	}

	public long getRollNo() {
		return rollNo;
	}

	public void setRollNo(long rollNo) {
		this.rollNo = rollNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getClgName() {
		return clgName;
	}

	public void setClgName(String clgName) {
		this.clgName = clgName;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override
	public String toString() {
		return "Student [stuId=" + stuId + ", rollNo=" + rollNo + ", name=" + name + ", clgName=" + clgName + ", age="
				+ age + "]";
	}

}
