package com.example.sms.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	static final String URL="jdbc:mysql://localhost:3306/studentdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
	static final String USER="root";
	static final String PASSWORD="4658";
	
	static {
		
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Connected");
		}
		catch(Exception e) {
			e.printStackTrace();
			
		}
		
	}
	public static Connection getConnection() throws SQLException{
		return DriverManager.getConnection(URL,USER,PASSWORD);
	}
}
