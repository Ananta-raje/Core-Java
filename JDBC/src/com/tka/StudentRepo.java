package com.tka;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentRepo {

	String url = "jdbc:mysql://localhost:3306/school";
	String username = System.getenv("DB_USERNAME");
	String password = System.getenv("DB_PASSWORD");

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
	public void updateStudent(Student student, int id) {
		String sql = """
				   Update student set name = ? where id = ?
				""";

		try (Connection c = DriverManager.getConnection(url, username, password);
				PreparedStatement preparedstatement = c.prepareStatement(sql);) {

//			Statement s = c.createStatement();
//
//			String sql = "Update student set name = 'Aman' where id = 1";
//			s.executeUpdate(sql);
//
//			System.out.println("Updated successfully");
//
//			c.close();

			preparedstatement.setString(1, student.getName());
			preparedstatement.setInt(2, id);

			int result = preparedstatement.executeUpdate();

			if (result > 0) {
				System.out.println("Update operation successfully!!");
			} else {
				System.out.println("Updation failed");
			}

		} catch (SQLException e) {
			System.out.println("Database connection failed");
			e.printStackTrace();
		}

	}

	// delete Student

	public void deleteStudent(int id) {

		String sql = """
				Delete from student where id = ?
				""";
		try (Connection c = DriverManager.getConnection(url, username, password);
				PreparedStatement preparedStatement = c.prepareStatement(sql);) {

			preparedStatement.setInt(1, id);

			int result = preparedStatement.executeUpdate();

			if (result > 0) {
			    System.out.println("Student deleted successfully!");
			} else {
			    System.out.println("Student not found!");
			}

//			Statement s = c.createStatement();
//
//			s.executeUpdate("Delete from student where id = 1");

		} catch (SQLException e) {
			System.out.println("Database connection failed");
			e.printStackTrace();
		}
	}

	// Get Student by Id
	public void getStudentById(int id) {

		String sql = """
				Select * from student where id = ?
				""";
		try (Connection c = DriverManager.getConnection(url, username, password);
				PreparedStatement preparedStatement = c.prepareStatement(sql);) {

//			Statement s = c.createStatement();
//
//			ResultSet resultset = s.executeQuery("Select * from student where id = 1");
//
//			resultset.next();
//
//			Student student = mapRow(resultset);
//
//			System.out.println(student);
//
//			c.close();

			preparedStatement.setInt(1, id);

			try (ResultSet result = preparedStatement.executeQuery();) {
				if (result.next()) {
					Student student = mapRow(result);
					System.out.println(student);
				} else {
					System.out.println("Student Not found at this ID");
				}
			}

		} catch (SQLException e) {
			System.out.println("Database connection failed");
			e.printStackTrace();
		}
	}

	// Get all Student

	public void getAllStudents() {

		String sql = """
				Select * from student
				""";

		try (Connection c = DriverManager.getConnection(url, username, password);
				PreparedStatement preparedStatement = c.prepareStatement(sql)) {

			try (ResultSet result = preparedStatement.executeQuery();) {
				
				int count = 0;
				while (result.next()) {
					Student stu = mapRow(result);

					System.out.println(stu);
					count++;
				}
				
				if (count == 0) {
					System.out.println("No student found");
				}
			}

		} catch (SQLException e) {
			System.out.println("Database connection failed");
			e.printStackTrace();
		}
	}

	
	
	
	
	public Student mapRow(ResultSet resultSet) throws SQLException {

		Student s = new Student();

		s.setId(resultSet.getInt("id"));
		s.setName(resultSet.getString("name"));
		s.setSchoolName(resultSet.getString("schoolName"));

		return s;
	}
	
	
	public void testConnection() {

	    try (Connection c = DriverManager.getConnection(url, username, password)) {

	        System.out.println("Database connected successfully!");

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
}
