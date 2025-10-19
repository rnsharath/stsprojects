package com.sharath.literaldepinjection.using.properties.file;

import org.springframework.beans.factory.annotation.Value;

public class Labour 
{
	@Value("${labour.name}")
	private String name;
	
	@Value("${labour.typeOfWork}")
	private String typeOfWork;
	
	@Value("${labour.age}")
	private int age;
	
/*	
  This is required when Annotation is used before the Setter method
	public String name() {
		return name;
	}
	
	@Value("${labour.name}")
	public void setName(String name) {
		this.name = name;
	}
	
	public String getTypeOfWork() {
		return typeOfWork;
	}
	@Value("${labour.typeOfWork}")
	public void setTypeOfWork(String typeOfWork) {
		this.typeOfWork = typeOfWork;
	}
	
	public int getAge() {
		return age;
	}
	
 	@Value("${labour.age}")
	public void setAge(int age) {
		this.age = age;
	}
	*/
	public void displayLabourInfo()
	{
		System.out.println("Labour name : "+name+" Labour work: "+typeOfWork+" Labour age :"+age);
	}
}
