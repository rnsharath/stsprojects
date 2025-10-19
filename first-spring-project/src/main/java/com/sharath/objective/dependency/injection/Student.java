package com.sharath.objective.dependency.injection;

public class Student 
{
	private int id;
	private MathCheat matcheat;// = new MathCheat();
	
	public void cheating()
	{
		matcheat.matchCheat();
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setMatcheat(MathCheat matcheat) {
		this.matcheat = matcheat;
	}
}
