package com.sharath.autowired;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class Body {

	public static void main(String[] args) 
	{
		//SpringApplication.run(Body.class, args);
		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
		Human human = context.getBean("human",Human.class);
		human.startPump();
		((AbstractApplicationContext) context).close();
	}

}
