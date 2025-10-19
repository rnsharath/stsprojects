package com.sharath.objective.dependency.injection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Client {

	public static void main(String[] args) 
	{
		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
		Student stu = context.getBean("objectivestudent",Student.class);
		AnotherStudent anotherstudent = context.getBean("objectiveanotherstudent",AnotherStudent.class);
        stu.cheating();
        anotherstudent.cheating();
        ((AbstractApplicationContext) context).close();

	}

}
