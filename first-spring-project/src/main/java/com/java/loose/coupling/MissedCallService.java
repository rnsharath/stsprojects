package com.java.loose.coupling;

public class MissedCallService implements Service
{

	@Override
	public void service() 
	{
		System.out.println("Missed call service is Activated");
	}

}
