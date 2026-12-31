
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" session="true"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<h1>

		${sessionScope.time }

		<hr>
		${sessionScope.time.name }

		<hr>
		${sessionScope.time.marks }
	</h1>
	<hr>

	<h1>${applicationScope.actor }</h1>

	<hr>

	${pageContext.request.contextPath}


</body>
</html>