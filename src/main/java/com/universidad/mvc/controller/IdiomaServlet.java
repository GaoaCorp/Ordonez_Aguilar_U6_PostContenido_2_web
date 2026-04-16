package com.universidad.mvc.controller;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Locale;

/**
 * Selector de idioma. Guarda el Locale elegido en la sesion del usuario
 * y redirige a la pagina anterior (Referer) o al listado de productos.
 */
@WebServlet("/idioma")
public class IdiomaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        String lang = req.getParameter("lang");

        if (lang != null && (lang.equals("es") || lang.equals("en"))) {
            HttpSession session = req.getSession(true);
            session.setAttribute("locale", new Locale(lang));
            session.setAttribute("lang", lang);
        }

        String referer = req.getHeader("Referer");
        if (referer != null && !referer.isEmpty()) {
            resp.sendRedirect(referer);
        } else {
            resp.sendRedirect(req.getContextPath() + "/productos");
        }
    }
}
