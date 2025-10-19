package com.sharath.aop;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect
{
  @Before("execution(* com.sharath.aop.ShoppingCart.checkOut(..))")
  public void beforeLogger()
  {
	  
	  System.out.println("Inside the Before Logger");
  }
  
  @After("execution(* com.sharath.aop.ShoppingCart.checkOut(..))")
  public void afterLogger()
  {
	  System.out.println("Inside the After Logger");
  }
}


