package com.mycompany.gestioninventariojava;

import com.mycompany.gestioninventariojava.model.Inventario;
import com.mycompany.gestioninventariojava.model.Producto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class InventarioTest {

    private Inventario inventario;
    private Producto p1, p2;

    @BeforeEach
    public void setUp() {
        inventario = new Inventario();
        p1 = new Producto("001", "Laptop", "Dell XPS", 1500.0, 5);
        p2 = new Producto("002", "Mouse", "Logitech", 25.0, 20);
    }

    @Test
    public void testAgregarProducto() {
        assertTrue(inventario.agregarProducto(p1));
        assertEquals(p1, inventario.buscarProductoPorCodigo("001"));
    }

    @Test
    public void testAgregarProductoDuplicado() {
        assertTrue(inventario.agregarProducto(p1));
        assertFalse(inventario.agregarProducto(p1));
    }

    @Test
    public void testEliminarProducto() {
        inventario.agregarProducto(p1);
        assertTrue(inventario.eliminarProducto("001"));
        assertNull(inventario.buscarProductoPorCodigo("001"));
    }

    @Test
    public void testEliminarProductoInexistente() {
        assertFalse(inventario.eliminarProducto("999"));
    }

    @Test
    public void testBuscarProductoPorCodigo() {
        inventario.agregarProducto(p2);
        Producto encontrado = inventario.buscarProductoPorCodigo("002");
        assertNotNull(encontrado);
        assertEquals("Mouse", encontrado.getNombre());
    }

    @Test
    public void testBuscarProductoPorCodigoInexistente() {
        assertNull(inventario.buscarProductoPorCodigo("123"));
    }

    @Test
    public void testBuscarProductoPorNombre() {
        inventario.agregarProducto(p1);
        inventario.agregarProducto(p2);
        List<Producto> resultados = inventario.buscarProductoPorNombre("Laptop");
        assertEquals(1, resultados.size());
        assertEquals("Laptop", resultados.get(0).getNombre());
    }

    @Test
    public void testBuscarProductoPorNombreInexistente() {
        inventario.agregarProducto(p1);
        List<Producto> resultados = inventario.buscarProductoPorNombre("Teclado");
        assertTrue(resultados.isEmpty());
    }

    @Test
    public void testListarProductos() {
        assertTrue(inventario.listarProductos().isEmpty());
        inventario.agregarProducto(p1);
        inventario.agregarProducto(p2);
        assertEquals(2, inventario.listarProductos().size());
    }
}
