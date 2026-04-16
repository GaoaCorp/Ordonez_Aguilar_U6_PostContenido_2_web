<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"   uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"  %>

<fmt:setLocale value="${not empty sessionScope.lang ? sessionScope.lang : 'es'}"/>
<fmt:setBundle basename="messages"/>

<c:set var="esEditar" value="${modo == 'editar'}"/>

<!DOCTYPE html>
<html lang="${not empty sessionScope.lang ? sessionScope.lang : 'es'}">
<head>
    <meta charset="UTF-8">
    <title>
        <c:choose>
            <c:when test="${esEditar}"><fmt:message key="form.titulo.editar"/></c:when>
            <c:otherwise><fmt:message key="form.titulo.nuevo"/></c:otherwise>
        </c:choose>
        - <fmt:message key="app.titulo"/>
    </title>
    <link rel="stylesheet" href="<c:url value='/assets/css/styles.css'/>">
</head>
<body>

<header class="topbar">
    <div class="topbar-left">
        <h1><fmt:message key="app.titulo"/></h1>
    </div>
    <div class="topbar-right">
        <span class="usuario-info">
            <fmt:message key="app.bienvenida"/>,
            <strong>${sessionScope.usuarioActual.username}</strong>
        </span>
        <span class="idioma-selector">
            <fmt:message key="idioma.selector"/>:
            <a href="<c:url value='/idioma?lang=es'/>">ES</a> |
            <a href="<c:url value='/idioma?lang=en'/>">EN</a>
        </span>
        <a class="btn btn-secondary" href="<c:url value='/logout'/>">
            <fmt:message key="app.cerrarSesion"/>
        </a>
    </div>
</header>

<main class="container">

    <h2>
        <c:choose>
            <c:when test="${esEditar}"><fmt:message key="form.titulo.editar"/></c:when>
            <c:otherwise><fmt:message key="form.titulo.nuevo"/></c:otherwise>
        </c:choose>
    </h2>

    <c:if test="${not empty errores}">
        <div class="alert-error">
            <ul>
                <c:forEach var="e" items="${errores}">
                    <li><c:out value="${e.value}"/></li>
                </c:forEach>
            </ul>
        </div>
    </c:if>

    <form method="post" action="<c:url value='/productos'/>" class="form-producto" autocomplete="off">

        <input type="hidden" name="accion" value="guardar">
        <c:if test="${esEditar}">
            <input type="hidden" name="id" value="<c:out value='${id}'/>">
        </c:if>

        <label>
            <fmt:message key="form.nombre"/>:
            <input type="text" name="nombre" maxlength="120"
                   value="<c:out value='${nombre}'/>"
                   class="${not empty errores.nombre ? 'input-error' : ''}">
            <c:if test="${not empty errores.nombre}">
                <span class="campo-error"><c:out value="${errores.nombre}"/></span>
            </c:if>
        </label>

        <label>
            <fmt:message key="form.categoria"/>:
            <input type="text" name="categoria" maxlength="80"
                   value="<c:out value='${categoria}'/>">
        </label>

        <label>
            <fmt:message key="form.precio"/>:
            <input type="text" name="precio" inputmode="decimal"
                   value="<c:out value='${precio}'/>"
                   class="${not empty errores.precio ? 'input-error' : ''}">
            <c:if test="${not empty errores.precio}">
                <span class="campo-error"><c:out value="${errores.precio}"/></span>
            </c:if>
        </label>

        <label>
            <fmt:message key="form.stock"/>:
            <input type="text" name="stock" inputmode="numeric"
                   value="<c:out value='${stock}'/>"
                   class="${not empty errores.stock ? 'input-error' : ''}">
            <c:if test="${not empty errores.stock}">
                <span class="campo-error"><c:out value="${errores.stock}"/></span>
            </c:if>
        </label>

        <div class="form-actions">
            <button type="submit" class="btn btn-primary">
                <fmt:message key="form.guardar"/>
            </button>
            <a class="btn btn-secondary" href="<c:url value='/productos'/>">
                <fmt:message key="form.cancelar"/>
            </a>
        </div>

    </form>

</main>

</body>
</html>
