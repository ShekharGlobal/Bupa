<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Ranbir Cabs - Estimated Rent</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<main class="card">
    <p class="eyebrow">RANBIR CABS</p>
    <h1>Cab Rent Estimate</h1>
    <dl>
        <dt>Cab type</dt><dd><c:out value="${cab.cabType}"/></dd>
        <dt>Rent per hour</dt><dd>₹<fmt:formatNumber value="${cab.rentPerHr}" minFractionDigits="2" maxFractionDigits="2"/></dd>
        <dt>Duration</dt><dd><c:out value="${cab.durationInHrs}"/> hours</dd>
    </dl>
    <div class="total">Estimated total <strong>₹<fmt:formatNumber value="${cabRent}" minFractionDigits="2" maxFractionDigits="2"/></strong></div>
    <a class="button" href="${pageContext.request.contextPath}/">Calculate Again</a>
</main>
</body>
</html>
