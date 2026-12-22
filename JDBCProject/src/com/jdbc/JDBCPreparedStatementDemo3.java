package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

// This program demonstrates how to prevent SQL Injection
// attacks using JDBC PreparedStatement.
public class JDBCPreparedStatementDemo3 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter Username here: ");
		String username = scanner.nextLine();
		
		System.out.print("Enter Password Here: ");
		String password = scanner.nextLine();
		
		String driver = "com.mysql.cj.jdbc.Driver";
		String URL = "jdbc:mysql://localhost:3306/batch79jdbc";
		String dbusername = "root";
		String dbpassword = "nagumca123";
		
		try {
			Class.forName(driver);
			Connection con = DriverManager.getConnection(URL, dbusername, dbpassword);
			String query = "SELECT balance FROM bank WHERE username = ? and password = ?";
			PreparedStatement preparedStatement =  con.prepareStatement(query);
			preparedStatement.setString(1, username);
			preparedStatement.setString(2, password);
			ResultSet res = preparedStatement.executeQuery();
			
			if(res.next()) {
				System.out.println("Balance : " + res.getDouble(1));
			} else {
				System.out.println("Invalid Credentials");
			}
			
			con.close();
			scanner.close();
			 
		} catch (Exception e) {
			System.out.println(e);
		}
	}

}
