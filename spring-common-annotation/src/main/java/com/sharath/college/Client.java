package com.sharath.college;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;

@SpringBootApplication
public class Client {

	public static void main(String[] args) 
	{
		//SpringApplication.run(Client.class, args);
		ApplicationContext context = new AnnotationConfigApplicationContext(CollegeConfig.class);
		College college =context.getBean("college",College.class);
		college.test();
		//college.teach();
		((AnnotationConfigApplicationContext) context).close();
	}

}
