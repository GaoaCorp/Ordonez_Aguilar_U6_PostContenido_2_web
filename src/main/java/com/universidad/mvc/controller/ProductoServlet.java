package com.universidad.mvc.controller;

import com.universidad.mvc.model.Producto;
import com.universidad.mvc.service.ProductoService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Controlador principal del CRUD de productos.
 * Enruta por el parametro "accion": listar, nuevo, editar, guardar, eliminar.
 * Protege todas las rutas verificando la sesion activa.
 */
@WebServlet("/productos")
public class ProductoServlet extends HttpServlet {

    private static final String VIEW_LISTA = "/WEB-INF/views/lista.jsp";
    private static final String VIEW_FORMULARIO = "/WEB-INF/views/formulario.jsp";

    private final ProductoService service = ProductoService.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        if (!verificarSesion(req, resp)) return;

        String accion = Optional.ofNullable(req.getParameter("accion")).orElse("listar");

        switch (accion) {
            case "nuevo":
                mostrarFormularioNuevo(req, resp);
                break;
            case "editar":
                mostrarFormularioEditar(req, resp);
                break;
            case "eliminar":
                eliminar(req, resp);
                break;
            default:
                listar(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        if (!verificarSesion(req, resp)) return;

        String accion = Optional.ofNullable(req.getParameter("accion")).orElse("guardar");

        if ("guardar".equals(accion)) {
            guardar(req, resp);
        } else {
            resp.sendRedirect(req.getContextPath() + "/productos");
        }
    }

    // =====================================================================
    // Proteccion de rutas
    // =====================================================================
    private boolean verificarSesion(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("usuarioActual") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return false;
        }
        return true;
    }

    // =====================================================================
    // Acciones
    // =====================================================================
    private void listar(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("productos", service.listar());
        forward(req, resp, VIEW_LISTA);
    }

    private void mostrarFormularioNuevo(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("modo", "nuevo");
        forward(req, resp, VIEW_FORMULARIO);
    }

    private void mostrarFormularioEditar(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = parsearIntSeguro(req.getParameter("id"), 0);
        Optional<Producto> producto = service.buscarPorId(id);

        if (producto.isEmpty()) {
            resp.sendRedirect(req.getContextPath()
                    + "/productos?error=Producto+no+encontrado");
            return;
        }

        Producto p = producto.get();
        req.setAttribute("modo", "editar");
        req.setAttribute("id", p.getId());
        req.setAttribute("nombre", p.getNombre());
        req.setAttribute("categoria", p.getCategoria());
        req.setAttribute("precio", p.getPrecio());
        req.setAttribute("stock", p.getStock());
        forward(req, resp, VIEW_FORMULARIO);
    }

    private void guardar(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String idStr = req.getParameter("id");
        String nombre = req.getParameter("nombre");
        String precioStr = req.getParameter("precio");
        String stockStr = req.getParameter("stock");
        String categoria = req.getParameter("categoria");

        Map<String, String> errores = validar(nombre, precioStr, stockStr);

        if (!errores.isEmpty()) {
            req.setAttribute("errores", errores);
            req.setAttribute("modo", (idStr == null || idStr.isEmpty()) ? "nuevo" : "editar");
            req.setAttribute("id", idStr);
            req.setAttribute("nombre", nombre);
            req.setAttribute("precio", precioStr);
            req.setAttribute("stock", stockStr);
            req.setAttribute("categoria", categoria);
            forward(req, resp, VIEW_FORMULARIO);
            return;
        }

        int id = parsearIntSeguro(idStr, 0);
        double precio = Double.parseDouble(precioStr);
        int stock = Integer.parseInt(stockStr);
        String nombreLimpio = nombre.trim();
        String categoriaLimpia = (categoria == null) ? "" : categoria.trim();

        Producto producto = new Producto(id, nombreLimpio, categoriaLimpia, precio, stock);

        if (id > 0) {
            service.actualizar(producto);
            resp.sendRedirect(req.getContextPath()
                    + "/productos?mensaje=actualizado");
        } else {
            service.guardar(producto);
            resp.sendRedirect(req.getContextPath()
                    + "/productos?mensaje=guardado");
        }
    }

    private void eliminar(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        HttpSession session = req.getSession(false);
        Object usuario = (session != null) ? session.getAttribute("usuarioActual") : null;

        if (usuario == null || !"ADMIN".equals(obtenerRol(usuario))) {
            resp.sendRedirect(req.getContextPath()
                    + "/productos?error=No+tiene+permisos+para+eliminar");
            return;
        }

        int id = parsearIntSeguro(req.getParameter("id"), 0);
        service.eliminar(id);
        resp.sendRedirect(req.getContextPath() + "/productos?mensaje=eliminado");
    }

    // =====================================================================
    // Validacion
    // =====================================================================
    private Map<String, String> validar(String nombre, String precioStr, String stockStr) {

        Map<String, String> errores = new LinkedHashMap<>();

        if (nombre == null || nombre.trim().isEmpty()) {
            errores.put("nombre", "El nombre del producto es obligatorio.");
        } else if (nombre.trim().length() > 100) {
            errores.put("nombre", "El nombre no debe superar los 100 caracteres.");
        }

        if (precioStr == null || precioStr.trim().isEmpty()) {
            errores.put("precio", "El precio es obligatorio.");
        } else {
            try {
                double precio = Double.parseDouble(precioStr);
                if (precio < 0) {
                    errores.put("precio", "El precio no puede ser negativo.");
                }
            } catch (NumberFormatException e) {
                errores.put("precio", "El precio debe ser un numero valido (ej: 19.99).");
            }
        }

        if (stockStr == null || stockStr.trim().isEmpty()) {
            errores.put("stock", "El stock es obligatorio.");
        } else {
            try {
                int stock = Integer.parseInt(stockStr);
                if (stock < 0) {
                    errores.put("stock", "El stock no puede ser negativo.");
                }
            } catch (NumberFormatException e) {
                errores.put("stock", "El stock debe ser un numero entero.");
            }
        }

        return errores;
    }

    // =====================================================================
    // Helpers
    // =====================================================================
    private void forward(HttpServletRequest req, HttpServletResponse resp, String view)
            throws ServletException, IOException {
        req.getRequestDispatcher(view).forward(req, resp);
    }

    private int parsearIntSeguro(String valor, int porDefecto) {
        if (valor == null || valor.trim().isEmpty()) return porDefecto;
        try {
            return Integer.parseInt(valor);
        } catch (NumberFormatException e) {
            return porDefecto;
        }
    }

    private String obtenerRol(Object usuario) {
        try {
            return (String) usuario.getClass().getMethod("getRol").invoke(usuario);
        } catch (Exception e) {
            return "";
        }
    }
}
