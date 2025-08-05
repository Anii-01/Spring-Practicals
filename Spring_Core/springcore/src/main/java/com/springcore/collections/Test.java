package com.springcore.collections;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	
	public static void main(String args[])
	{
		ApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/collections/CollectionConfig.xml");
		Employee employee = (Employee) context.getBean("employee1");
		System.out.println(employee.getName());
		System.out.println(employee.getPhones());
		System.out.println(employee.getAddresses());
		System.out.println(employee.getCources());
		
		System.out.println(employee.getProp());
	}
}
