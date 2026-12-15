package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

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

}
