package com.sharath.autowired;

public class Heart
{
	private String nameOfTheAnimal;
	private int noOfHeart;
	
	public void pump()
	{
		System.out.println("Heart is Pumping");
		System.out.println("Alive");
	}

	public String getNameOfTheAnimal() {
		return nameOfTheAnimal;
	}

	public void setNameOfTheAnimal(String nameOfTheAnimal) {
		this.nameOfTheAnimal = nameOfTheAnimal;
	}

	public int getNoOfHeart() {
		return noOfHeart;
	}

	public void setNoOfHeart(int noOfHeart) {
		this.noOfHeart = noOfHeart;
	}

	
}
