package com.Blogsphere.BlogApi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Database connection class
public class BaseRepository {

	protected Connection connection;
	
	public BaseRepository(){
		String url = "jdbc:mysql://localhost:3306/blog_db";
		String usString = "root";
		String passString = "password";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			this.connection = DriverManager.getConnection(url,usString,passString);
			
		} catch (SQLException e) {
			// A fatal error with the connection itself.
			throw new RuntimeException("Failed to connect to the database!", e);
		} catch (ClassNotFoundException e) {
			// This is a fatal error, the driver is not on the class-path.
			throw new RuntimeException("MySQL JDBC Driver not found!", e);
		}
	}
}
