<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>
		<c:out value="${ 'Hello' }"></c:out>
	</h1>

	<hr>

	<c:set var="num" value="${500}" scope="session">
	</c:set>

	<br>
	<h1>
		<c:out value="${num}"></c:out>
		<br>

		<c:out value="${sessionScope.num}"></c:out>
	</h1>

	<hr>


	<c:if test="${num%2==0}">
		<h1 style="color: green;">
			<c:out value="${ 'Its Even' }"></c:out>
		</h1>
	</c:if>

	<hr>


	<c:choose>
		<c:when test="${num%2==1}">
			<h1 style="color: red;">
				<c:out value="${ 'Its ODD' }"></c:out>
			</h1>
		</c:when>
		<c:otherwise>
			<h1 style="color: blue;">
				<c:out value="${ 'Its EVEN' }"></c:out>
			</h1>

		</c:otherwise>
	</c:choose>


	<hr>

	<c:forEach var="x" begin="1" end="10" step="1">

		<c:choose>
			<c:when test="${x<=5}">
				<h1 style="color: blue;">
					<c:out value="${x}"></c:out>
				</h1>
			</c:when>
			<c:otherwise>
					<h1 style="color: red;">
					<c:out value="${x}"></c:out>
				</h1>
			</c:otherwise>
		</c:choose>

		<br>

	</c:forEach>




</body>
</html>