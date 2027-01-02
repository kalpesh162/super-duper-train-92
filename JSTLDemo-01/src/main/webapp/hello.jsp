<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
 <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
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

<c:set var="num" value="${500}">
</c:set>

<br>
<h1>
<c:out value="${num}"></c:out>
</h1>
</body>
</html>