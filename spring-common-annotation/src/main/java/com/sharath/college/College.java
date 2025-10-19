package com.sharath.college;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class College 
{
	@Autowired
	private Principal principal;
	
	@Autowired
	@Qualifier("scienceTeacher")
	private Teacher teacher;
	
	@Value("${college.collegeName}")
	private String collegeName;
	
	
/*	public College(Principal principal) 
	{
		this.principal = principal;
	}
	*/
	/* public Principal getPrincipal() {
		return principal;
	}

	public void setPrincipal(Principal principal) {
		this.principal = principal;
	}
	
	public void setTeacher(Teacher teacher) {
		this.teacher = teacher;
	}
	*/
	public void test()
	{
		principal.principalInfo();
		teacher.teach();
		System.out.println("Test method called");
		System.out.println("My College Name is : "+collegeName);
	}
}
