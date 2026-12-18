package com.dao;



import java.util.List;

import com.model.Student;

public interface StudentDAO {
	
	int addStudent(Student student);
	int removeStudent(int id);
	public int updateStudent(Student student);
	Student findStudentById(int id);
	List<Student> getAllStudents();

}
