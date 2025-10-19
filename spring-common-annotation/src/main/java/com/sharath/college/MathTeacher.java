package com.sharath.college;

import org.springframework.stereotype.Component;

@Component
public class MathTeacher implements Teacher
{
	@Override
	public void teach() 
	{	
		System.out.println("I am a maths teacher");
	}
}
