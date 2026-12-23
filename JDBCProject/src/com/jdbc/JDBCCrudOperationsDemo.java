package com.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.model.StudentDTO;
import com.utility.DatabaseConfiguration;

public class JDBCCrudOperationsDemo {
	
	Connection con = null;

	public void insert(StudentDTO student) {
		try {
			con  = DatabaseConfiguration.getConnection();
			String query = "INSERT into Student Values(?, ?, ?, ?)";
			PreparedStatement preparedStatement = con.prepareStatement(query);
			preparedStatement.setInt(1, student.getId());
			preparedStatement.setString(2, student.getName());
			preparedStatement.setString(3, student.getCourse());
			preparedStatement.setString(4, student.getAddress());
			int row = preparedStatement.executeUpdate();
			if (row > 0) {
				System.out.println(row + " Row(s) Inserted");
			} else {
				System.out.println("Somwthing went wrong");
			}
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void selectAll() {
		try {
			con = DatabaseConfiguration.getConnection();
			String query = "SELECT * FROM Student";
			PreparedStatement preparedStatement = con.prepareStatement(query);
			ResultSet res = preparedStatement.executeQuery();
			while (res.next()) {
				System.out.println(
						res.getInt(1) + " | " + res.getString(2) + " | " + res.getString(3) + " | " + res.getString(4));
			}
			con.close();
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void selectStudentById(int id) {
		try {
			con = DatabaseConfiguration.getConnection();
			String query = "SELECT * FROM Student WHERE id = ?";
			PreparedStatement preparedStatement = con.prepareStatement(query);
			preparedStatement.setInt(1, id);
			ResultSet res = preparedStatement.executeQuery();
			if (res.next()) {
				System.out.println("------ Student Details ------");
				System.out.println("Id      : " + res.getInt(1));
				System.out.println("Name    : " + res.getString(2));
				System.out.println("Course  : " + res.getString(3));
				System.out.println("Address : " + res.getString(4));
			} else {
				System.out.println("Student Not Found with id " + id);
			}
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void updateStudent(StudentDTO student) {
		try {
			con = DatabaseConfiguration.getConnection();
			String query = "UPDATE Student SET name = ? , course = ?, address = ? WHERE id = ?";
			PreparedStatement preparedStatement = con.prepareStatement(query);
			preparedStatement.setString(1, student.getName());
			preparedStatement.setString(2, student.getCourse());
			preparedStatement.setString(3, student.getAddress());
			preparedStatement.setInt(4, student.getId());
			int row = preparedStatement.executeUpdate();
			if (row > 0) {
				System.out.println("Student Data Updated Successfully...");
			} else {
				System.out.println("Student Not Found with Id: " + student.getId());
			}
			con.close();
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void deleteStudent(int id) {
		try {
			con = DatabaseConfiguration.getConnection();
			String query = "DELETE FROM student WHERE id = ?";
			PreparedStatement preparedStatement = con.prepareStatement(query);
			preparedStatement.setInt(1, id);
			int row = preparedStatement.executeUpdate();
			if (row > 0) {
				System.out.println("Student Data Deleted Successfully...");
			} else {
				System.out.println("Student Not Found with Id: " + id);
			}

		} catch (Exception e) {
			System.out.println(e);
		}
	}

}
