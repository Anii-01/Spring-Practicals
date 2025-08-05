package com.spring.orm;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.spring.orm.dao.StudentDao;
import com.spring.orm.entities.Student;

public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hibernate Application..." );
        
        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
        StudentDao studentDao = context.getBean("studentDao",StudentDao.class);
        
        //Insert Student
        //Student s1 = new Student(111,"Aniket Phand","Pune");
        //int r = studentDao.insert(s1);
        //System.out.println("Done "+ r);
        
        System.out.println("Welcome...!!");
        Scanner sc = new Scanner(System.in);
        boolean flag = true;
        while(flag)
        {
        	System.out.println("Press 1 for Add Student");
        	System.out.println("Press 2 for Display All Students");
        	System.out.println("Press 3 for Display Single Students");
        	System.out.println("Press 4 for Delete Student");
        	System.out.println("Press 5 for Update Student");
        	System.out.println("Press 6 for Exit");
        	
        	
        	try {
        		
        		int input = sc.nextInt();
        	
        		switch(input)
        		{
	        		case 1:
	        			//Add New Student;
	        			System.out.println("Enter Student Id: ");
	        			int id = sc.nextInt();
	        			sc.nextLine();
	        			System.out.println("Enter Student Name: ");
	        			String name = sc.nextLine();
	        			System.out.println("Enter Student City: ");
	        			String city = sc.nextLine();
	        			
	        			Student s = new Student();
	        			s.setStudentId(id);
	        			s.setStudentName(name);
	        			s.setStudentCity(city);
	        			
	        			int res = studentDao.insert(s);
	        			System.out.println("Student Added!!");
	        			
	        			break;
	        			
	        		case 2:
	        			//Display All Students
	        			List<Student> allStudents = studentDao.getAllStudents();
	        			for(Student st: allStudents)
	        			{
	        				System.out.println("Name: "+st.getStudentName());
	        				System.out.println("Id: "+st.getStudentId());
	        				System.out.println("City: "+st.getStudentCity());
	        				System.out.println("========================================");
	        			}
	        			
	        			break;
	        			
	        		case 3:
	        			//Get Single Student data
	        			System.out.println("Enter user Id: ");
	        			int uId2 = sc.nextInt();
	        			Student s2 = studentDao.getStudent(uId2);
	    
	        			System.out.println("Name: "+s2.getStudentName());
	    				System.out.println("Id: "+s2.getStudentId());
	    				System.out.println("City: "+s2.getStudentCity());
	    				System.out.println("============================================");
	        			
	    				break;
	    				
	        		case 4:
	        			//Delete Student
	        			System.out.println("Enter user Id : ");
	        			int uId3 = sc.nextInt();
	        			studentDao.deleteStudent(uId3);
	        			System.out.println("Student delete Succesffully!!");
	        			
	        			break;
	        			
	        		case 5:
	        			//Update Student
	        			System.out.println("Updating Student..");
	        			System.out.println("Enter ID : ");
	        			int uId4 = sc.nextInt();
	        			Student std1 = studentDao.getStudent(uId4);
	        			System.out.println("Current Details: ");
	        			System.out.println("Name: "+std1.getStudentName());
	    				System.out.println("Id: "+std1.getStudentId());
	    				System.out.println("City: "+std1.getStudentCity());
	    				
	    				System.out.println("--------------------------------------------");
	    				System.out.println("Do you want to Update Name :");
	    				System.out.println("Press 1 for : YES /n Press 0 for NO");
	    				int choice = sc.nextInt();
	    				sc.nextLine();
	    				String newName="";
	    				switch(choice)
	    				{
	    					case 1:
	    						System.out.println("Enter Name");
	    						newName = sc.nextLine();
	    						std1.setStudentName(newName);
	    						break;
	    						
	    					case 0:
	    						newName = std1.getStudentName();
	    						break;
	    			
	    					default:
	    						break;
	    				}
	    				
	    				System.out.println("--------------------------------------------");
	    				System.out.println("Do you want to Update City :");
	    				System.out.println("Press 1 for : YES /n Press 0 for NO");
	    				int choice2 = sc.nextInt();
	    				sc.nextLine();
	    				String newCity="";
	    				switch(choice2)
	    				{
	    					case 1:
	    						System.out.println("Enter City");
	    						newCity = sc.nextLine();
	    						std1.setStudentName(newCity);
	    						break;
	    						
	    					case 0:
	    						newCity = std1.getStudentCity();
	    						break;
	    			
	    					default:
	    						break;
	    				}
	    				
	    			Student updatedStudent = new Student();
	    			updatedStudent.setStudentId(uId4);
	    			updatedStudent.setStudentName(newName);
	    			updatedStudent.setStudentCity(newCity);
	    			
	    			studentDao.updateStudent(updatedStudent);
	    			System.out.println("Student Details Updated Successfully!!!");
	    			break;
	        			
	        		case 6:
	        			
	        			//Exit
	        			flag = false;
        		}        		
        	}catch(Exception e) {
        			System.out.println("Invalid Input try with another one..");
        			System.out.println(e.getMessage());
        	}
        }
        System.out.println("Thanks for using App...!!");
    }
}    
