package com.nani.aop.AOP.Demo.aspect;

import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionAspect {
	
	 @AfterThrowing(
		        pointcut = "execution(* com.nani.aop.AOP.Demo.service.*.*(..))",
		        throwing = "ex"
		    )
		    public void handleException(Exception ex){

		        System.out.println("Exception handled by AOP: "
		                + ex.getMessage());
		    }

}
