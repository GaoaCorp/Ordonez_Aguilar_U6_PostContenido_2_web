<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"   uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"  %>

<fmt:setLocale value="${not empty sessionScope.lang ? sessionScope.lang : 'es'}"/>
<fmt:setBundle basename="messages"/>

<!DOCTYPE html>
<html lang="${not empty sessionScope.lang ? sessionScope.lang : 'es'}">
<head>
    <meta charset="UTF-8">
    <title><fmt:message key="login.titulo"/> - <fmt:message key="app.titulo"/></title>
    <link rel="stylesheet" href="<c:url value='/assets/css/styles.css'/>">
</head>
<body class="login-body">

<div class="login-card">
    <h1><fmt:message key="app.titulo"/></h1>
    <h2><fmt:message key="login.titulo"/></h2>

    <div class="idioma-selector">
        <a href="<c:url value='/idioma?lang=es'/>">Espa&ntilde;ol</a> |
        <a href="<c:url value='/idioma?lang=en'/>">English</a>
    </div>

    <c:if test="${not empty errorLogin}">
        <div class="alert-error">
            <c:out value="${errorLogin}"/>
        </div>
    </c:if>

    <form method="post" action="<c:url value='/login'/>" autocomplete="off">
        <label>
            <fmt:message key="login.usuario"/>:
            <input type="text" name="username"
                   value="<c:out value='${username}'/>"
                   required autofocus>
        </label>

        <label>
            <fmt:message key="login.password"/>:
            <input type="password" name="password" required>
        </label>

        <button type="submit" class="btn btn-primary">
            <fmt:message key="login.entrar"/>
        </button>
    </form>

    <div class="credenciales-prueba">
        <strong><fmt:message key="login.credencialesPrueba"/>:</strong>
        <ul>
            <li>admin / Admin123!</li>
            <li>viewer / View456!</li>
        </ul>
    </div>
</div>

</body>
</html>
