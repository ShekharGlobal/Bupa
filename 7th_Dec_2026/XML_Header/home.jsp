<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Home</title>
</head>
<body>
    <h1><c:out value="${message}"/></h1>
    <a href="${pageContext.request.contextPath}/user/form">Create a new user</a>
</body>
</html>
