<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" isErrorPage="true"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>



	<h1 style="color: blue; font-family: cursive;">

		<%=exception%>

		<br>

		<%=exception.getMessage()%>
		<br>

		<%
		exception.getStackTrace();
		%>

		<br>

		<%=exception.getCause()%>


	</h1>


</body>
</html>