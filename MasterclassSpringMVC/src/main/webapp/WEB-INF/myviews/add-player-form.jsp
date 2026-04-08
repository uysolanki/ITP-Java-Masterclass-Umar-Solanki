<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">

</head>
<body>
	<form:form action="savePlayer1" modelAttribute="player" method="post">
			Enter Jersey Number : <form:input path="jno" />	<br>
			Enter Player Name : <form:input path="pname" /> <br>
			Enter Matches Played : <form:input path="mp" /> <br>
			Enter Runs Scored : <form:input path="rs" /> <br>
			
			<input type="submit" name="s1" value="Add Player">
	</form:form >
	
</body>
</html>