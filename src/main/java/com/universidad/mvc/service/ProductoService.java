package com.universidad.mvc.service;

import com.universidad.mvc.dao.ProductoDAO;
import com.universidad.mvc.model.Producto;

import java.util.List;
import java.util.Optional;

/**
 * Capa de servicio. Encapsula la logica de negocio relacionada con productos
 * y delega la persistencia al DAO. El Servlet nunca debe invocar directamente al DAO.
 */
public class ProductoService {

    private static final ProductoService INSTANCE = new ProductoService();

    private final ProductoDAO dao = ProductoDAO.getInstance();

    private ProductoService() {
    }

    public static ProductoService getInstance() {
        return INSTANCE;
    }

    public List<Producto> listar() {
        return dao.listar();
    }

    public Optional<Producto> buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    public Producto guardar(Producto producto) {
        return dao.guardar(producto);
    }

    public boolean actualizar(Producto producto) {
        return dao.actualizar(producto);
    }

    public boolean eliminar(int id) {
        return dao.eliminar(id);
    }
}
