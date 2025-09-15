package com.mycompany.gestioninventariojava.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Inventario {
    private HashMap<String, Producto> productos;

    public Inventario() {
        productos = new HashMap<>();
    }

    public boolean agregarProducto(Producto p) {
        if (productos.containsKey(p.getCodigo())) {
            return false;
        }
        productos.put(p.getCodigo(), p);
        return true;
    }

    public boolean eliminarProducto(String codigo) {
        if (productos.containsKey(codigo)) {
            productos.remove(codigo);
            return true;
        }
        return false;
    }

    public Producto buscarProductoPorCodigo(String codigo) {
        return productos.get(codigo);
    }

    public List<Producto> buscarProductoPorNombre(String nombre) {
        List<Producto> encontrados = new ArrayList<>();
        for (Producto p : productos.values()) {
            if (p.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                encontrados.add(p);
            }
        }
        return encontrados;
    }

    public List<Producto> listarProductos() {
        return new ArrayList<>(productos.values());
    }
}
