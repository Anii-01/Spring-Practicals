package com.aop.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.aspectj.lang.annotation.After;

@Aspect
@Component
public class MyAspect {
	
	//advices-
			//* :- all return types
		@Before("execution(* com.aop.service.PaymentServiceImpl.makePayment(..))")
		public void printBefore()
		{
			System.out.println("Payment stared..");
		}

		
		@After("execution(* com.aop.service.PaymentServiceImpl.makePayment(..))")
		public void printAfter()
		{
			System.out.println("Payment done..");
		}
	

}
