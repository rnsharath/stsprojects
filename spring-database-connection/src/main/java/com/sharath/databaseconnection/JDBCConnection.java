package com.sharath.databaseconnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Value;

public class JDBCConnection 
{
	@Value("${oracle.userName}")
	private String userName;
	
	@Value("${oracle.password}")
	private String password;
	
	@Value("${oracle.URL}")
	private String URL;
	
/*
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getURL() {
		return URL;
	}
	public void setURL(String uRL) {
		URL = uRL;
	}
*/
	public void display()
	{
		System.out.println("UserName : "+userName);
		System.out.println("Password : "+password);
		System.out.println("DB URL : "+URL);
	}
	
	
	public void getJDBCConnection()
	{
		
		 Connection connection = null;
	        try {
	            // Establish the connection
	            connection = DriverManager.getConnection(URL, userName, password);

	            if (connection != null) {
	                System.out.println("Connected to the Oracle database successfully!");
	                // You can now perform database operations here (e.g., execute queries)
	            } else {
	                System.out.println("Failed to establish connection to the Oracle database.");
	            }

	        } catch (SQLException e) {
	            System.err.println("SQL Exception: " + e.getMessage());
	            e.printStackTrace();
	        } finally {
	            // Close the connection in the finally block
	            try {
	                if (connection != null && !connection.isClosed()) {
	                    connection.close();
	                    System.out.println("Connection closed.");
	                }
	            } catch (SQLException e) {
	                System.err.println("Error closing connection: " + e.getMessage());
	                e.printStackTrace();
	            }
	        }
	}
}
