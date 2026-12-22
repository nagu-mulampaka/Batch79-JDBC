package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

// Program to demonstrate dynamic insertion of student records into a MySQL 
// database using JDBC PreparedStatement.
public class JDBCPreparedStatementDemo2 {
	
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter Id Number Here: ");
		int id = scanner.nextInt();
		scanner.nextLine(); // Consume the newline character
		
		System.out.print("Enter Name Here: ");
		String name = scanner.nextLine();
		
		System.out.print("Enter Course Here: ");
		String course = scanner.nextLine();
		
		System.out.print("Enter Address Here: ");
		String address = scanner.nextLine();
		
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
			preparedStatement.setInt(1, id);
			preparedStatement.setString(2, name);
			preparedStatement.setString(3, course);
			preparedStatement.setString(4, address);
			
			// Step 4 : Execute the Queries
			int n = preparedStatement.executeUpdate();
			
			if(n > 0) {
				System.out.println(n + " Row(S) Inserted");
			} else {
				System.out.println("Something went worng");
			}
			
			// Step 5 : Close the Connection
			con.close();
			scanner.close();
			
		} catch (Exception e) {
			System.out.println(e);
		}
		
	}

}
