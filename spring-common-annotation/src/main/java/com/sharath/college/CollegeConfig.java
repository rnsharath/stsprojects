package com.sharath.college;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;


@Configuration
@ComponentScan(basePackages="com.sharath.college")
@PropertySource("classpath:college-info.properties")
public class CollegeConfig 
{
	/*
	@Bean
    public Teacher mathTeacherBean()
	{
		return new MathTeacher();
	}
	
	@Bean
    public Principal principalBean()
	{
		return new Principal();
	}

	@Bean
    public College collegeBean()
	{
		 // Dependency Injection using Constructor
		   //College college = new College(principalBean());
		// Dependency Injection using Setter
		College college = new College();
		//college.setPrincipal(principalBean());
		//college.setTeacher(mathTeacherBean());
		return college;
	}
		*/
}
