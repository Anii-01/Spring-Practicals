<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.time.LocalDateTime"%>
<%@page isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Help Page</title>
</head>
<body>

	<h1>Hello..</h1>

	<%
	String name = (String) request.getAttribute("name");
	String rollStr = (String) request.getAttribute("rollnumber");
	Integer rollnumber = Integer.parseInt(rollStr); // only if you need it as Integer
	LocalDateTime time = (LocalDateTime) request.getAttribute("time");
	%>

	<h1>
		Hello my name is:
		<%=name%></h1>
		
	<h1>
	Hello my name is
	${name}
	</h1>
		
	<h1>
		Hello roll number is:
		<%=rollnumber%></h1>
	<h1>
		Date And Time is:
		<%=time.toString()%></h1>

	<hr>
	${marks}

	<hr>

	<c:forEach var="item" items="${marks}">
		<h1>${item}</h1>
	</c:forEach>


</body>
</html>
