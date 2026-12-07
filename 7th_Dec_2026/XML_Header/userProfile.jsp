<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>User Profile</title>
</head>
<body>
    <h1>User Profile</h1>
    <p>ID: <c:out value="${user.id}"/></p>
    <p>Name: <c:out value="${user.name}"/></p>
    <p>Email: <c:out value="${user.email}"/></p>
    <h2><c:out value="${message}"/></h2>
</body>
</html>
