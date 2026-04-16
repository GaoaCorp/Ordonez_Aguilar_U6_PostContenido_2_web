package com.universidad.mvc.controller;

import com.universidad.mvc.model.Usuario;
import com.universidad.mvc.service.UsuarioService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Optional;

/**
 * Controlador de autenticacion. Renderiza el formulario de login (GET)
 * y procesa el envio de credenciales (POST). Guarda al usuario en sesion.
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final int SESION_MINUTOS = 30;

    private final UsuarioService usuarioService = UsuarioService.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session != null && session.getAttribute("usuarioActual") != null) {
            resp.sendRedirect(req.getContextPath() + "/productos");
            return;
        }
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        Optional<Usuario> resultado = usuarioService.autenticar(username, password);

        if (resultado.isPresent()) {
            HttpSession session = req.getSession(true);
            session.setAttribute("usuarioActual", resultado.get());
            session.setMaxInactiveInterval(SESION_MINUTOS * 60);
            resp.sendRedirect(req.getContextPath() + "/productos");
        } else {
            req.setAttribute("errorLogin", "Credenciales incorrectas. Intente de nuevo.");
            req.setAttribute("username", username);
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
        }
    }
}
