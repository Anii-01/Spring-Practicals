package com.spring.jdbc.dao;

import com.spring.jdbc.entities.Student;

//for loose coupling
public interface StudentDao {
	
	public int insert(Student student);

}
