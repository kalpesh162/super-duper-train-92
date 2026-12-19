package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.StudentDAO;
import com.dao.StudentDAOImpl;
import com.model.Student;

@WebServlet("/update")
public class StudentUpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private StudentDAO dao;

	@Override
	public void init() throws ServletException {
		dao = new StudentDAOImpl();
	}

	public StudentUpdateServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		String name = request.getParameter("name");
		double marks = Double.parseDouble(request.getParameter("marks"));

		int id = Integer.parseInt(request.getParameter("id"));
		Student student = new Student(name, marks);
		student.setId(id);

		// pass Student
		int res = dao.updateStudent(student);

		// get Result
		if (res > 0) {
			out.print("<h1> SUCCESS !!! </h1>");
			RequestDispatcher rd = request.getRequestDispatcher("/read");
			rd.forward(request, response);
		} else {
			out.print("<h1> FAILED !!! </h1>");
		}

	}

}
