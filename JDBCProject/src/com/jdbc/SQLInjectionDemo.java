package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;


// Program to demonstrates SQL Injection vulnerability using JDBC Statement.

// SQL Injection Test Input 
// Username: ' OR '1'='1' -- 
// Password: anything
public class SQLInjectionDemo {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter Username : ");
		String username = scanner.nextLine();
		
		System.out.print("Enter Password Here: ");
		String password = scanner.nextLine();
		
		String driver = "com.mysql.cj.jdbc.Driver";
		String URL = "jdbc:mysql://localhost:3306/batch79jdbc";
		String dbusername = "root";
		String dbpassword = "nagumca123";
		
		try {
			
			// Step 1 - Register the Driver
			Class.forName(driver);
			
			// Step 2 - Establish the Connection
			Connection con = DriverManager.getConnection(URL, dbusername, dbpassword);
			
			// Step 3 - Create Statement Object
			Statement stmt = con.createStatement();
			
			// Step 4 - Execute the Queries
			String query = "SELECT balance FROM bank WHERE username = '" + username + "' AND password = '" + password + "'";
			ResultSet res = stmt.executeQuery(query);
			
			if(res.next()) {
				System.out.println("Balance is " + res.getDouble(1));
			} else {
				System.out.println("Invalid Credentials");
			}
			
			// Step 5 - Close the Connection
			con.close();
			scanner.close();
			
		} catch (Exception e) {
			System.out.println(e);
		}

	}

}
