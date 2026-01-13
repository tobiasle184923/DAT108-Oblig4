<!-- html -->
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="no">
<head>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/simple.css">
    <title>Innloggingsskjema</title>
</head>
<body>
<h1>Logg inn</h1>


<c:if test="${not empty feilmelding}">
    <p style="color:red;"><c:out value="${feilmelding}"/></p>
</c:if>

<form method="post">
    <label for="mobil">Mobil</label>
    <input id="mobil" type="number" name="mobil"/>

    <label for="passord">Passord</label>
    <input id="passord" type="password" name="passord"/>

    <input type="submit" value="Logg inn"/>

    <p>Ny bruker?</p>
    <a href="paameldingsskjema">Registrer deg her</a>
</form>
</body>
</html>
