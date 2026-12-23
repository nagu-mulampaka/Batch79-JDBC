package com.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConfiguration {

	public static final String DRIVER = "com.mysql.cj.jdbc.Driver";
	public static final String URL = "jdbc:mysql://localhost:3306/batch79jdbc";
	public static final String DB_USERNAME = "root";
	public static final String DB_PASSWORD = "nagumca123";

	static Connection con = null;

	public static Connection getConnection() {
		try {
			Class.forName(DRIVER);
			con = DriverManager.getConnection(URL, DB_USERNAME, DB_PASSWORD);
		} catch (Exception e) {
			System.out.println(e);
		}
		return con;
	}

}
