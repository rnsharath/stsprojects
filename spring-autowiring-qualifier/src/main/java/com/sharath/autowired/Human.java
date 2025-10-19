package com.sharath.autowired;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Human 
{
	@Autowired
	@Qualifier("octopusHeart")
	private Heart heart;
	
/*	public Human() 
	{
		System.out.println("Default Constructor is called");
	}
	
	public Human(Heart heart) {
		this.heart = heart;
		System.out.println("Constructor is called");
	}
	
	public void setHeart(Heart heart) {
		this.heart = heart;
		System.out.println("Setter method is called");
	}
	*/
	public void startPump()
	{
		if(heart !=null)
		{	
			heart.pump();
			System.out.println("Name of the Animal: "+heart.getNameOfTheAnimal()+" & Number of heart: "+heart.getNoOfHeart());
		}
		else 
			System.out.println("You are dead");
	}
}
