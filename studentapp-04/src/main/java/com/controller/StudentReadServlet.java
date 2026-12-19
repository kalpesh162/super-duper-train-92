package com.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.StudentDAO;
import com.dao.StudentDAOImpl;
import com.model.Student;

@WebServlet("/read")
public class StudentReadServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private StudentDAO dao;

	@Override
	public void init() throws ServletException {
		dao = new StudentDAOImpl();
	}

	public StudentReadServlet() {

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		List<Student> students = dao.getAllStudents();

		out.print("<head>");
		out.print("<link rel='stylesheet' href='./css/table.css'>");
		out.print("</head>");

		out.print("<table>");
		out.print("<tr>");
		out.print("<th>" + "ID" + "</th>");
		out.print("<th>" + "NAME" + "</th>");
		out.print("<th>" + "MARKS" + "</th>");
		out.print("<th>" + "DELETE" + "</th>");
		out.print("<th>" + "UPDATE" + "</th>");
		out.print("</tr>");

		for (Student student : students) {
			out.print("<tr>");
			out.print("<td>" + student.getId() + "</td>");
			out.print("<td>" + student.getName() + "</td>");
			out.print("<td>" + student.getMarks() + "</td>");
			out.print("<td>");
			out.print("<a href='delete?id=" + student.getId() + "' >" + "DELETE" + "</a>");
			out.print("</td>");
			out.print("<td>");
			out.print("<a href='updateform?id=" + student.getId() + "' >" + "UPDATE" + "</a>");
			out.print("</td>");
			out.print("</tr>");
		}

		out.print("</table>");
	}

}
