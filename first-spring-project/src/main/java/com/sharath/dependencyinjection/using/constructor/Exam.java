package com.sharath.dependencyinjection.using.constructor;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Exam {

	public static void main(String[] args) 
	{
		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
        Student stud = context.getBean("studentconstuctor",Student.class);
        stud.displayStudentInfo();
        ((AbstractApplicationContext) context).close();
	}

}
