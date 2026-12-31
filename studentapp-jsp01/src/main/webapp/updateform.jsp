<%@page import="com.model.Student"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Update Form</title>
<link rel='stylesheet' href='./css/form.css'>
</head>
<body>

	<%
	Student s = (Student) request.getAttribute("stud");
	%>

	<form action="update" method="get">

		Id : <input type="text" name="id" value="<%=s.getId()%>"
			readonly="readonly"> <br> Name : <input type="text"
			name="name" value="<%=s.getName()%>"> <br> Marks : <input
			type="text" name="marks" value="<%=s.getMarks()%>"> <br>

		<input type="submit" value="UPDATE">

	</form>



</body>
</html>