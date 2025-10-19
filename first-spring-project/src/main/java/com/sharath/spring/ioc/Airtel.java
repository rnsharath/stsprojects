package com.sharath.spring.ioc;

public class Airtel implements Sim
{
	@Override	
	public void calling()
	{
		System.out.println("Calling from Airtel sim");
	}
	
	@Override
	public void data()
	{
		System.out.println("Browsing from Airtel sim");
	}
}
