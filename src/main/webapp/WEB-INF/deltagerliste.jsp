<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/simple.css">

	<title>Deltagerliste</title>
</head>
<body>
    <p>Innlogget som: ${deltager.mobil} / ${deltager.fornavn} ${deltager.etternavn}</p>

	<h2>Deltagerliste</h2>
	<table>
		<tr>
			<th>Kjønn</th>
			<th align="left">Navn</th>
			<th align="left">Mobil</th>
		</tr>

        <c:forEach var="d" items="${deltagere}">

        <tr style="${d.mobil == deltager.mobil ? 'background-color: lightgreen; color: black;' : ''}">
            <td align="center">
                <c:choose>
                    <c:when test="${d.kjonn eq 'K'}">&#9792;</c:when>
                    <c:when test="${d.kjonn eq 'M'}">&#9794;</c:when>
                    <c:otherwise></c:otherwise>
                </c:choose>
            </td>
            <td><c:out value="${d.fornavn}"/> <c:out value="${d.etternavn}"/></td>
            <td><c:out value="${d.mobil}"></c:out></td>
        </tr>
        </c:forEach>
	</table>

        <form action="loggut" method="post">
        <button type="submit">Logg ut</button>
        </form>
</body>
</html>
