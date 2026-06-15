<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
</head>
<body>

	<h2>
		<spring:message code="userlogin.login" />
	</h2>

	<form action="authenticate" method="post">

		<label><spring:message code="userlogin.username" /></label> <input
			type="email" name="email" value="r@gmail.com" /> <br /> <br /> <label><spring:message
				code="userlogin.password" /></label> <input type="password" name="password"
			value="r@123" /> <br /> <br /> <input type="submit" value="<spring:message code="userlogin.login" />" >

	</form>

	<h3>
		<a href="login?language=en">English</a>
	</h3>
	<h3>
		<a href="login?language=hi">Hindi</a>
	</h3>

</body>
</html>