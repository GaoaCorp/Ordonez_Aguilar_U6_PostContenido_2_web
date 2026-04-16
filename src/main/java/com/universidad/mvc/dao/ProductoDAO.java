package com.universidad.mvc.dao;

import com.universidad.mvc.model.Producto;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * DAO en memoria para productos. Implementado como Singleton thread-safe
 * para simular la persistencia durante el ciclo de vida de la aplicacion.
 */
public class ProductoDAO {

    private static final ProductoDAO INSTANCE = new ProductoDAO();

    private final ConcurrentHashMap<Integer, Producto> almacen = new ConcurrentHashMap<>();
    private final AtomicInteger secuencia = new AtomicInteger(0);

    private ProductoDAO() {
        cargarDatosIniciales();
    }

    public static ProductoDAO getInstance() {
        return INSTANCE;
    }

    private void cargarDatosIniciales() {
        guardar(new Producto(0, "Teclado mecanico", "Perifericos", 45.90, 12));
        guardar(new Producto(0, "Mouse inalambrico", "Perifericos", 22.50, 30));
        guardar(new Producto(0, "Monitor 24''", "Pantallas", 189.99, 8));
        guardar(new Producto(0, "Auriculares Bluetooth", "Audio", 59.00, 25));
    }

    public List<Producto> listar() {
        return new ArrayList<>(almacen.values());
    }

    public Optional<Producto> buscarPorId(int id) {
        return Optional.ofNullable(almacen.get(id));
    }

    public Producto guardar(Producto producto) {
        if (producto.getId() <= 0) {
            producto.setId(secuencia.incrementAndGet());
        } else if (producto.getId() > secuencia.get()) {
            secuencia.set(producto.getId());
        }
        almacen.put(producto.getId(), producto);
        return producto;
    }

    public boolean actualizar(Producto producto) {
        if (producto.getId() <= 0 || !almacen.containsKey(producto.getId())) {
            return false;
        }
        almacen.put(producto.getId(), producto);
        return true;
    }

    public boolean eliminar(int id) {
        return almacen.remove(id) != null;
    }
}
