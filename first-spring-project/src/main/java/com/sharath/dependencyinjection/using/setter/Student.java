package com.sharath.dependencyinjection.using.setter;

public class Student 
{
	String studentID;
	String studentName;
	
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	
	public void setStudentID(String studentID) {
		this.studentID = studentID;
	}

	public void displayStudentName()
	{
		System.out.println("Student Name :"+studentName+" Student ID : "+studentID);
	}

}
