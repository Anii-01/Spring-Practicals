package com.aop;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.aop.service.PaymentService;
import com.aop.service.PaymentServiceImpl;

public class App {
	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
		PaymentService obj = context.getBean("payment", PaymentService.class);
		
		//auth,print-Payment started..
		obj.makePayment(123);
	}
}
