<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@page isELIgnored="false"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>File Uploaded Results</title>
</head>

<body>

	<!-- Message from controller -->
	<h1>${msg}</h1>
	
	<!-- Prepare image URL -->
	<c:url value="/resources/image/${filename}" var="imageUrl" />

	<!-- Display uploaded image -->
	<img alt="profile image" src="${imageUrl}" style="max-width: 300px;" />

</body>
</html>
