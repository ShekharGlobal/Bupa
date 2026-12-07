<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>User Form</title>
</head>
<body>
    <h1>Create User</h1>
    <form action="${pageContext.request.contextPath}/user/submit" method="post">
        Name: <input type="text" name="name" /><br/>
        Email: <input type="text" name="email" /><br/>
        <input type="submit" value="Submit"/>
    </form>
</body>
</html>
