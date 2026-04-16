<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"   uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"  %>

<fmt:setLocale value="${not empty sessionScope.lang ? sessionScope.lang : 'es'}"/>
<fmt:setBundle basename="messages"/>

<!DOCTYPE html>
<html lang="${not empty sessionScope.lang ? sessionScope.lang : 'es'}">
<head>
    <meta charset="UTF-8">
    <title><fmt:message key="app.titulo"/></title>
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
            (<c:out value="${sessionScope.usuarioActual.rol}"/>)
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

    <div class="actions-bar">
        <a class="btn btn-primary" href="<c:url value='/productos?accion=nuevo'/>">
            + <fmt:message key="menu.nuevo"/>
        </a>
    </div>

    <c:if test="${not empty param.mensaje}">
        <div class="alert-success">
            <c:choose>
                <c:when test="${param.mensaje == 'guardado'}">
                    <fmt:message key="msg.guardado"/>
                </c:when>
                <c:when test="${param.mensaje == 'actualizado'}">
                    <fmt:message key="msg.actualizado"/>
                </c:when>
                <c:when test="${param.mensaje == 'eliminado'}">
                    <fmt:message key="msg.eliminado"/>
                </c:when>
                <c:otherwise>
                    <c:out value="${param.mensaje}"/>
                </c:otherwise>
            </c:choose>
        </div>
    </c:if>

    <c:if test="${not empty param.error}">
        <div class="alert-error">
            <c:out value="${param.error}"/>
        </div>
    </c:if>

    <table class="tabla-productos">
        <thead>
            <tr>
                <th><fmt:message key="tabla.id"/></th>
                <th><fmt:message key="tabla.nombre"/></th>
                <th><fmt:message key="tabla.categoria"/></th>
                <th><fmt:message key="tabla.precio"/></th>
                <th><fmt:message key="tabla.stock"/></th>
                <th><fmt:message key="tabla.acciones"/></th>
            </tr>
        </thead>
        <tbody>
            <c:choose>
                <c:when test="${empty productos}">
                    <tr>
                        <td colspan="6" class="sin-datos">
                            <fmt:message key="tabla.sinDatos"/>
                        </td>
                    </tr>
                </c:when>
                <c:otherwise>
                    <c:forEach var="p" items="${productos}">
                        <tr>
                            <td>${p.id}</td>
                            <td><c:out value="${p.nombre}"/></td>
                            <td><c:out value="${p.categoria}"/></td>
                            <td>
                                <fmt:formatNumber value="${p.precio}"
                                                  type="currency"
                                                  currencySymbol="$"
                                                  minFractionDigits="2"
                                                  maxFractionDigits="2"/>
                            </td>
                            <td>${p.stock}</td>
                            <td class="col-acciones">
                                <a class="btn btn-small btn-edit"
                                   href="<c:url value='/productos'>
                                            <c:param name='accion' value='editar'/>
                                            <c:param name='id' value='${p.id}'/>
                                         </c:url>">
                                    <fmt:message key="btn.editar"/>
                                </a>

                                <c:if test="${sessionScope.usuarioActual.rol == 'ADMIN'}">
                                    <a class="btn btn-small btn-delete"
                                       href="<c:url value='/productos'>
                                                <c:param name='accion' value='eliminar'/>
                                                <c:param name='id' value='${p.id}'/>
                                             </c:url>"
                                       onclick="return confirm('<fmt:message key="btn.confirmarEliminar"/>');">
                                        <fmt:message key="btn.eliminar"/>
                                    </a>
                                </c:if>
                            </td>
                        </tr>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
        </tbody>
    </table>

</main>

</body>
</html>
