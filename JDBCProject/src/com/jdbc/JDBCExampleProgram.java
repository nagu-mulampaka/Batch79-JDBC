package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class JDBCExampleProgram {

	public static void main(String[] args) {

		String driver = "com.mysql.cj.jdbc.Driver";
		String URL = "jdbc:mysql://localhost:3306/batch79jdbc";
		String username = "root";
		String password = "nagumca123";

		String query1 = "insert into student values(2, 'Sella Hemanth Kumar', 'Python Full Stack', 'Visakhapatnam');";

		try {

			// Step 1 : Register the Driver
			Class.forName(driver);

			// Step 2 : Establish the Connection
			Connection con = DriverManager.getConnection(URL, username, password);

			// Step 3 : Create Statement Object
			Statement stmt = con.createStatement();

			// Step 4 : Execute Query
			int n = stmt.executeUpdate(query1);
			if (n > 0) {
				System.out.println(n + " Row(s) Inserted");
			} else {
				System.out.println("something went wrong !!");
			}

			// Step 5 : close the connection
			con.close();
		} catch (Exception e) {
			System.out.println(e);
		}

	}

}
