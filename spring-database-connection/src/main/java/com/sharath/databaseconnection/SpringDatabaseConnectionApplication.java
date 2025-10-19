package com.sharath.databaseconnection;

import javax.sql.DataSource;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class SpringDatabaseConnectionApplication {

	public static void main(String[] args) 
	{
		//SpringApplication.run(SpringDatabaseConnectionApplication.class, args);
		//System.out.println("Hello World");
		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
		JDBCConnection conn = context.getBean("databaseconnectionobject",JDBCConnection.class);
		conn.display();
		conn.getJDBCConnection();
		//DataSource datasource = JDBCConnection.getOracleDataSource();
	}

}
