<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/simple.css">

<title>Påmeldingsbekreftelse</title>
</head>
<body>
	<h2>Påmeldingsbekreftelse</h2>
	<p>Påmeldingen er mottatt for</p>
	<p>
		&nbsp;&nbsp;&nbsp;<c:out value="${deltager.fornavn}"></c:out><br />
		&nbsp;&nbsp;&nbsp;<c:out value="${deltager.etternavn}"></c:out><br />
		&nbsp;&nbsp;&nbsp;<c:out value="${deltager.mobil}"></c:out><br />
        &nbsp;&nbsp;
        <c:choose>
            <c:when test="${deltager.kjonn eq 'M'}">Mann</c:when>
            <c:when test="${deltager.kjonn eq 'K'}">Kvinne</c:when>
            <c:otherwise></c:otherwise>
        </c:choose>
	</p>
	<a href="${pageContext.request.contextPath}/deltagerliste">Gå til deltagerlisten</a>
</body>
</html>