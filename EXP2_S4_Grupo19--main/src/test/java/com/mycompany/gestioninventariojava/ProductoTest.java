package com.mycompany.gestioninventariojava;

import com.mycompany.gestioninventariojava.model.Producto;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductoTest {

    @Test
    public void testCrearProducto() {
        Producto p = new Producto("001", "Laptop", "Dell XPS", 1500.0, 5);
        assertEquals("001", p.getCodigo());
        assertEquals("Laptop", p.getNombre());
        assertEquals("Dell XPS", p.getDescripcion());
        assertEquals(1500.0, p.getPrecio());
        assertEquals(5, p.getCantidad());
    }

    @Test
    public void testSetPrecioValido() {
        Producto p = new Producto("002", "Mouse", "Logitech", 25.0, 10);
        p.setPrecio(30.0);
        assertEquals(30.0, p.getPrecio());
    }

    @Test
    public void testSetPrecioNegativo() {
        Producto p = new Producto("003", "Teclado", "Mecanico", 50.0, 8);
        assertThrows(IllegalArgumentException.class, () -> p.setPrecio(-10.0));
    }

    @Test
    public void testSetCantidadValida() {
        Producto p = new Producto("004", "Monitor", "Samsung 24", 200.0, 3);
        p.setCantidad(5);
        assertEquals(5, p.getCantidad());
    }

    @Test
    public void testSetCantidadNegativa() {
        Producto p = new Producto("005", "Auriculares", "Sony", 100.0, 2);
        assertThrows(IllegalArgumentException.class, () -> p.setCantidad(-1));
    }

    @Test
    public void testToString() {
        Producto p = new Producto("006", "Impresora", "HP LaserJet", 300.0, 4);
        String result = p.toString();
        assertTrue(result.contains("Impresora"));
        assertTrue(result.contains("300.0"));
    }
}
