package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

// Program to demonstrate INSERT operation using JDBC PreparedStatement.
public class JDBCPreparedStatementDemo1 {

	public static void main(String[] args) {
		
		String driver = "com.mysql.cj.jdbc.Driver";
		String URL = "jdbc:mysql://localhost:3306/batch79jdbc";
		String username = "root";
		String password = "nagumca123";
		
		try {
			
			// Step 1 : Register the Driver
			Class.forName(driver);
			
			// Step 2 : Establish the Connection
			Connection con = DriverManager.getConnection(URL, username, password);
			
			// Step 3 : Create PreparedStatement Object
			String query = "insert into student values(?, ?, ?, ?)";
			PreparedStatement preparedStatement = con.prepareStatement(query);
			preparedStatement.setInt(1, 3);
			preparedStatement.setString(2, "Kotni Prathibha Sai");
			preparedStatement.setString(3, "Java Full Stack");
			preparedStatement.setString(4, "Anakapalli");
			
			// Step 4 : Execute the Queries
			int n = preparedStatement.executeUpdate();
			
			if(n > 0) {
				System.out.println(n + " Row(s) Inserted");
			} else {
				System.out.println("Something went wrong");
			}
			
			// Step 5 : Close the Connection
			con.close();
			
		} catch (Exception e) {
			System.out.println(e);
		}

	}

}
