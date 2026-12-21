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

@WebServlet("/student")
public class FrontServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private StudentDAO studentDAO;

	@Override
	public void init() throws ServletException {
		studentDAO = new StudentDAOImpl();
	}

	public FrontServlet() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		System.out.println("I m In DOGet");

		if (request.getMethod().equals("GET")) {
			// response.sendRedirect("/studentapp-05/read");
			response.sendRedirect(request.getContextPath() + "/read");

			System.out.println(request.getContextPath());
		}
		

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		System.out.println("I m in doPost");
		
		String method = request.getMethod();

		if (method.equals("POST")) {
			String name = request.getParameter("name");
			double marks = Double.parseDouble(request.getParameter("marks"));

			Student student = new Student(name, marks);

			// Create Object of DAO

			// pass Student
			int res = studentDAO.addStudent(student);

			// get Result
			if (res > 0) {
				out.print("<h1> SUCCESS !!! </h1>");
				/*
				RequestDispatcher rd = request.getRequestDispatcher("/read");
				rd.forward(request, response);
				*/
				response.sendRedirect(request.getContextPath()+"/read");
			} else {
				out.print("<h1> FAILED !!! </h1>");
			}
		}
			
		
	}

}
