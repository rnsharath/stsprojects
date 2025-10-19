package com.java.loose.coupling;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AirtelCustomer {

	public static void main(String[] args) 
	{
		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
		Airtel airtel= context.getBean("airtel",Airtel.class);
		airtel.activateService();
		((AbstractApplicationContext) context).close();
	}

}
