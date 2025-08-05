<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page isELIgnored="false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body class="bg-light">
	<div class="container mt-5 p-4 bg-white shadow rounded">
		<h2 class="text-primary">${Header}</h2>
		<p class="text-muted">${Desc}</p>
		<hr>
		<h3>Welcome, ${user.username}</h3>
		<p><strong>Email:</strong> ${user.email}</p>
		<p><strong>Password:</strong> ${user.password} — try to keep it secure!</p>
	</div>
	<h1 style="color:green">${msg}</h1>
</body>

</html>