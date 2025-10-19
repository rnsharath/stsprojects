package com.sharath.literaldepinjection.using.properties.file;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LabourApp {

	public static void main(String[] args) 
	{
		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
		Labour lab = context.getBean("labourobject",Labour.class);
		lab.displayLabourInfo();
		((AbstractApplicationContext) context).close();
	}

}
