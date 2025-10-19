package com.sharath.dependencyinjection.using.constructor;

public class Student 
{
	private int studentID;
	private String studentName;

	
	public Student(int studentID, String studentName) {
		super();
		this.studentID = studentID;
		this.studentName = studentName;
	}


	public void displayStudentInfo()
	{
		System.out.println("Student Name :"+studentName+" Student ID : "+studentID);
	}
}
