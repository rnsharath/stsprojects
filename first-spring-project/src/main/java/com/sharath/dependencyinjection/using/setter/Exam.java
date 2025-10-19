package com.sharath.dependencyinjection.using.setter;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.ApplicationContext;


public class Exam {

	public static void main(String[] args)
	{
		ApplicationContext context =new ClassPathXmlApplicationContext("beans.xml");
		Student stud=context.getBean("student",Student.class);
		stud.displayStudentName();
		Student stud2=context.getBean("student2",Student.class);
		stud2.displayStudentName();
		((AbstractApplicationContext) context).close();
		
	}

}
