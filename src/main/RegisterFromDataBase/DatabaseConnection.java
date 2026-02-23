package main.RegisterFromDataBase;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

	// Database connection details for classicmodels

	private static final String URL = "jdbc:mysql://localhost:3306/classicmodels";
	private static final String USER = "root";
	private static final String PASSWORD = "Password";
	
    // Establish and return database connection

	public static Connection getConnection() throws Exception {
		return DriverManager.getConnection(URL, USER, PASSWORD);
	}

}
