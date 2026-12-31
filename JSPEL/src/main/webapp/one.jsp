<%@page import="com.model.Student"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@page import="java.util.Date"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%
       Student student=new Student(11,"Kalpesh",77.77);
    %>

	<% session.setAttribute("time", student); %>

	<hr>

	<%application.setAttribute("actor", "ShahRukh"); %>




</body>
</html>