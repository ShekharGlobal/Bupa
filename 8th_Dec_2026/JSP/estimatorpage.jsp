<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Ranbir Cabs - Rent Estimator</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<main class="card">
    <p class="eyebrow">RANBIR CABS</p>
    <h1>Welcome to Ranbir Cabs</h1>
    <p>Enter your trip details to estimate the cab rent.</p>
    <form:form method="post" action="${pageContext.request.contextPath}/calculateCabRent" modelAttribute="cab">
        <label for="cabType">Cab type</label>
        <form:input path="cabType" id="cabType" placeholder="e.g. Sedan" required="required"/>
        <form:errors path="cabType" cssClass="error"/>
        <label for="rentPerHr">Rent per hour (INR)</label>
        <form:input path="rentPerHr" id="rentPerHr" type="number" min="0.01" step="any" required="required"/>
        <form:errors path="rentPerHr" cssClass="error"/>
        <label for="durationInHrs">Duration (hours)</label>
        <form:input path="durationInHrs" id="durationInHrs" type="number" min="1" step="1" required="required"/>
        <form:errors path="durationInHrs" cssClass="error"/>
        <button type="submit">Calculate Cab Rent</button>
    </form:form>
    <p class="hint">Total rent = Rent per hour × Duration</p>
</main>
</body>
</html>
