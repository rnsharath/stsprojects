package com.sharath.aop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;

@SpringBootApplication
public class SpringAopDemoApplication {

	public static void main(String[] args) 
	{
		//SpringApplication.run(SpringAopDemoApplication.class, args);
		ApplicationContext context = new AnnotationConfigApplicationContext(BeanConfig.class);
		ShoppingCart cart =context.getBean(ShoppingCart.class);
		cart.checkOut("CANCELLED");
		((AbstractApplicationContext) context).close();
	}

}
