package com.java.loose.coupling;

public class DataService implements Service
{
	@Override
	public void service() 
	{
		System.out.println("Browsing service is Activated");
	}
}
