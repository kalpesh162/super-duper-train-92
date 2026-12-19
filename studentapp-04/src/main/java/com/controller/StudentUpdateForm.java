package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.StudentDAO;
import com.dao.StudentDAOImpl;
import com.model.Student;

@WebServlet("/updateform")
public class StudentUpdateForm extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private StudentDAO dao;

	@Override
	public void init() throws ServletException {
		dao = new StudentDAOImpl();
	}

	public StudentUpdateForm() {
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		out.print("<head>");
		out.print("<link rel='stylesheet' href='./css/form.css'>");
		out.print("</head>");
		int id = Integer.parseInt(request.getParameter("id"));

		Student student = dao.findStudentById(id);

		System.out.println("--->" + student.getName());
		System.out.println(student);
		out.print("<h1> STUDENT UPDATE FORM </h1>");
		out.print("<br>");
		out.print("<form action='update' method='get'>");
		out.print(" <label for='studentId'>Student ID:</label>");
		out.print("<input type='text' name='id' value='" + student.getId() + "' readonly >");
		out.print("<br>");
		out.print(" <label for='studentName'>Student Name:</label>");
		out.print("<input type='text' name='name' value='" + student.getName() + "' >");
		out.print("<br>");
		out.print(" <label for='studentMarks'>Student Marks:</label>");
		out.print("<input type='text' name='marks' value='" + student.getMarks() + "' >");
		out.print("<br>");
		out.print("<input type='submit' value='UPDATE'>");
		out.print("</form>");

	}

}
