<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    // La ruta raiz siempre delega al controlador Home para decidir destino.
    response.sendRedirect(request.getContextPath() + "/productos");
%>
