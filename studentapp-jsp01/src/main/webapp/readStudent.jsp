<%@page import="com.model.Student"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Students List</title>
<link rel='stylesheet' href='./css/table.css'>
</head>
<body>

	<%
	ArrayList<Student> studList = (ArrayList<Student>) request.getAttribute("list");
	%>

	<table>
		<tr>
			<th>ID</th>
			<th>NAME</th>
			<th>Marks</th>
			<th>UPDATE</th>
			<th>DELETE</th>
		</tr>
		<%
		for (Student s : studList) {
		%>
		<tr>
			<td><%=s.getId()%></td>
			<td><%=s.getName()%></td>
			<td><%=s.getMarks()%></td>
			<td>
				<%
				out.print("<a href='updateform?id=" + s.getId() + "'> UPDATE </a>");
				%>
			</td>
			<td>
				<%
				out.print("<a href='delete?id=" + s.getId() + "'> DELETE </a>");
				%>
			</td>
		</tr>

		<%} %>

	</table>




</body>
</html>