package com.sharath.spring.ioc;

public class Jio implements Sim
{
	@Override
	public void calling()
	{
		System.out.println("Calling from Jio sim");
	}
	
	@Override
	public void data()
	{
		System.out.println("Browsing from Jio sim");
	}
}
