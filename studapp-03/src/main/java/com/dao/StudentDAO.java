package com.dao;

import com.model.Student;

public interface StudentDAO {
	
	int addStudent(Student student);
	int removeStudent(int id);

}
