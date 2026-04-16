package com.universidad.mvc.controller;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Controlador de la ruta raiz. Redirige al listado de productos si hay sesion,
 * o al login en caso contrario.
 */
@WebServlet("")
public class HomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession(false);
        if (session != null && session.getAttribute("usuarioActual") != null) {
            resp.sendRedirect(req.getContextPath() + "/productos");
        } else {
            resp.sendRedirect(req.getContextPath() + "/login");
        }
    }
}
