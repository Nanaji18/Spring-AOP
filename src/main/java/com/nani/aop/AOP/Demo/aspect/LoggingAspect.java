package com.nani.aop.AOP.Demo.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
	
	 @Before("execution(* com.nani.aop.AOP.Demo.service.*.*(..))")
	    public void logBefore(JoinPoint joinPoint){

	        System.out.println("Method started: "
	                + joinPoint.getSignature().getName());
	    }

	    @After("execution(* com.nani.aop.AOP.Demo.service.*.*(..))")
	    public void logAfter(JoinPoint joinPoint){

	        System.out.println("Method finished: "
	                + joinPoint.getSignature().getName());
	    }

}
