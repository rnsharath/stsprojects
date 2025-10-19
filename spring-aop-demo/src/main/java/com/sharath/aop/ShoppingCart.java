package com.sharath.aop;

import org.springframework.stereotype.Component;

@Component
public class ShoppingCart 
{

	public void checkOut(String status)
	{
		//Logging
		// Authentication & Authorization
		//Sanitize the data
		System.out.println("Checkout method is called from Shopping cart");
	}
}
