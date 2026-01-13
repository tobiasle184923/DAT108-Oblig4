<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="no">
<head>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/simple.css">
    <script src="${pageContext.request.contextPath}/validering.js"></script>

	<title>Påmelding</title>
</head>

<body>
	<h2>Påmelding</h2>
    <c:if test="${not empty feilmelding}">
	    <p style="color:red;"><c:out value="${feilmelding}"/></p>
    </c:if>

    <fieldset>
<form action="${pageContext.request.contextPath}/paameldingsskjema" method="post" >
    <label for="fornavn">Fornavn</label>
        <input type="text" id="fornavn" name="fornavn" value="${deltager.fornavn}" />

    <label for="etternavn">Etternavn</label>
        <input type="text" id="etternavn" name="etternavn" value="${deltager.etternavn}">

    <label for="mobil">Mobil (8 siffer)</label>
        <input type="number" id="mobil" name="mobil" value="${deltager.mobil}">

    <label for="passord">Passord</label>
        <input type="password" id="passord" name="passord">

    <label for="passordRep">Passord repetert</label>
        <input type="password" id="passordRep" name="passordRep">
    <p>Kjønn</p>
    <label><input type="radio" name="kjonn" value="M"
                  <c:if test="${deltager.kjonn eq 'M'}">checked</c:if>> Mann</label>

    <label><input type="radio" name="kjonn" value="K"
                  <c:if test="${deltager.kjonn eq 'K'}">checked</c:if>> Kvinne</label>

    <input type="submit" value="Meld deg på"/>

    <p>Allerede registrert? </p>
    <a style="padding-bottom: 20px" href="innloggingsskjema">Trykk her for å logge inn</a>

</form>
    </fieldset>

</body>
</html>