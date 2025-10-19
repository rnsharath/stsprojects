package com.sharath.objective.dependency.injection;

public class AnotherStudent 
{
	private MathCheat cheat;// = new MathCheat();
	
	public void cheating()
	{
		cheat.matchCheat();
	}

	public void setCheat(MathCheat cheat) {
		this.cheat = cheat;
	}

	
}
