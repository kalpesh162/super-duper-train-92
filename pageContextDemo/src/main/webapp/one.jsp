<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%
	String name = "Hello";

	pageContext.setAttribute("key", name, pageContext.REQUEST_SCOPE);
	%>


	<%
	request.getRequestDispatcher("two.jsp").forward(request, response);
	%>

 <hr>

    
</body>
</html>