package com.tka;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StudentRepo {

	String url = "jdbc:mysql://localhost:3306/school";
	String username = "root";
	String password = "Ananta@123";

	public void createStudent(Student student) {

		String sql = """
				Insert into student(id, name, schoolName)values(?, ?, ?)
				""";

		try (Connection c = DriverManager.getConnection(url, username, password);
				PreparedStatement preparedStatement = c.prepareStatement(sql);) {
			// Class.forName("com.mysql.cj.jdbc.Driver");
//			Connection c = DriverManager.getConnection(url, username, password);

			// By using Statement
//			Statement s = c.createStatement();
//
//			String sql = "Insert into student(id, name, schoolName)values(1, 'Ananta', 'Tgpcet')";
//
//			int result = s.executeUpdate(sql);
//
//			if (result == 1) {
//				System.out.println("Creation operation successfully!");
//			} else {
//				System.out.println("Creation failed!!");
//			}
//			c.close();

			// By using PreparedStatement

			preparedStatement.setInt(1, student.getId());
			preparedStatement.setString(2, student.getName());

			preparedStatement.setString(3, student.getSchoolName());

			int rowAffected = preparedStatement.executeUpdate();

			if (rowAffected == 1) {
				System.out.println("Create student successfully");
			} else {
				System.out.println("Creation failed!!");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	// Update Student
	public void updateStudent() {

		try {
			Connection c = DriverManager.getConnection(url, username, password);

			Statement s = c.createStatement();

			String sql = "Update student set name = 'Aman' where id = 1";
			s.executeUpdate(sql);

			System.out.println("Updated successfully");

			c.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	// delete Student

	public void deleteStudent() {
		try {
			Connection c = DriverManager.getConnection(url, username, password);

			Statement s = c.createStatement();

			s.executeUpdate("Delete from student where id = 1");

			System.out.println("Deleted successfully");

			c.close();
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	// Get Student by Id
	public void getStudentById() {
		try {
			Connection c = DriverManager.getConnection(url, username, password);

			Statement s = c.createStatement();

			ResultSet resultset = s.executeQuery("Select * from student where id = 1");

			resultset.next();

			Student student = mapRow(resultset);

			System.out.println(student);

			c.close();
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	public Student mapRow(ResultSet resultSet) throws SQLException {

		Student s = new Student();

		s.setId(resultSet.getInt("id"));
		s.setName(resultSet.getString("name"));
		s.setSchoolName(resultSet.getString("schoolName"));

		return s;
	}
}
