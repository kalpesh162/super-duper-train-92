package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.model.Student;
import com.util.DBUtility;

public class StudentDAOImpl implements StudentDAO {

	@Override
	public int addStudent(Student student) {
		String query = "insert into student (name,marks) values(?,?)";

		try (Connection con = DBUtility.getDBConnection(); PreparedStatement ps = con.prepareStatement(query)) {

			ps.setString(1, student.getName());
			ps.setDouble(2, student.getMarks());

			int rowCount = ps.executeUpdate();

			if (rowCount > 0)
				return rowCount;
		} catch (Exception e) {
			System.out.println("While Adding Student   --->   " + e);
			// throw Exception
		}

		return 0;
	}

	@Override
	public int removeStudent(int id) {
		String query = "DELETE FROM student WHERE id=?";

		try (Connection con = DBUtility.getDBConnection(); PreparedStatement ps = con.prepareStatement(query)) {
			ps.setInt(1, id);
			int rowCount = ps.executeUpdate();
			if (rowCount > 0)
				return rowCount;
		} catch (Exception e) {
			System.out.println("While Deleting Student   --->   " + e);
			// throw Exception
		}

		return 0;
	}

	public int updateStudent(Student student) {
		try {
			Connection con = DBUtility.getDBConnection();
			String query = "UPDATE STUDENT SET name=? , marks=?  WHERE id=?";

			// Create PreparedStatement Object By Calling method from Connection
			PreparedStatement ps = con.prepareStatement(query);

			ps.setString(1, student.getName());
			ps.setDouble(2, student.getMarks());
			ps.setInt(3, student.getId());

			int rowCount = ps.executeUpdate();

			if (rowCount > 0) {
				System.out.println("Data UPDATE SUCESS...");
				return rowCount;
			}
		} catch (Exception e) {

			System.out.println("While Adding Student   --->   " + e);

		}
		return 0;
	}

	public List<Student> getAllStudents() {

		List<Student> list = new ArrayList<Student>();
		try {
			Connection con = DBUtility.getDBConnection();
			String SQL = "SELECT ID,NAME,MARKS FROM STUDENT";
			PreparedStatement ps = con.prepareStatement(SQL);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				Student student = new Student(rs.getString(2), rs.getDouble(3));
				student.setId(rs.getInt(1));
				list.add(student);
			}
		} catch (Exception e) {
			System.out.println("While Reading Student  " + e);
		}

		return list;
	}

	public Student findStudentById(int id) {
		Student student = null;
		try {
			Connection con = DBUtility.getDBConnection(); // String SQL = "SELECT ID,NAME,MARKS FROM STUDENT WHERE
															// ID=?";
			String SQL = "SELECT * FROM STUDENT WHERE ID=?";
			PreparedStatement ps = con.prepareStatement(SQL);
			ps.setInt(1, id);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				student = new Student(rs.getString(2), rs.getDouble(3));
				student.setId(rs.getInt(1));

			}
		} catch (Exception e) {
			System.out.println("While Reading Student  " + e);
		}

		return student;

	}

}
