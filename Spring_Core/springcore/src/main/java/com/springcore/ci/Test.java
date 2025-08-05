package com.springcore.ci;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		
		ApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/ci/configci.xml");
		Person person = (Person)  context.getBean("person1");
		System.out.println(person);
		
		//for Constructor Ambiguity practice
		Addition add = (Addition) context.getBean("add");
		add.doSum();
		
	}
}
