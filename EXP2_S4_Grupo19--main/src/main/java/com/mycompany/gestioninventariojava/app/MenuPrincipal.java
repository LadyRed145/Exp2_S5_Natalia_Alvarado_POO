package com.mycompany.gestioninventariojava.app;

import com.mycompany.gestioninventariojava.model.*;
import com.mycompany.gestioninventariojava.model.Inventario;
import com.mycompany.gestioninventariojava.model.Producto;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class MenuPrincipal {

    private Inventario inventario;
    private Scanner sc;

    public MenuPrincipal() {
        this.inventario = new Inventario();
        this.sc = new Scanner(System.in);
    }

    public void iniciar() {
        int opcion = -1;
        do {
            try {
                mostrarMenu();
                opcion = sc.nextInt();
                sc.nextLine();
                procesarOpcion(opcion);
            } catch (InputMismatchException e) {
                System.out.println("Error: Ingresa un numero valido en el menu");
                sc.nextLine();
            }
        } while (opcion != 0);
        sc.close();
    }

    private void mostrarMenu() {
        System.out.println("\n--- GESTION DE INVENTARIO ---");
        System.out.println("1. Agregar producto");
        System.out.println("2. Buscar producto por codigo");
        System.out.println("3. Buscar producto por nombre");
        System.out.println("4. Listar productos");
        System.out.println("5. Eliminar producto");
        System.out.println("0. Salir");
        System.out.print("Opcion: ");
    }

    private void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                agregarProducto();
                break;
            case 2:
                buscarPorCodigo();
                break;
            case 3:
                buscarPorNombre();
                break;
            case 4:
                listarProductos();
                break;
            case 5:
                eliminarProducto();
                break;
            case 0:
                System.out.println("Saliendo del sistema...");
                break;
            default:
                System.out.println("Opcion invalida");
        }
    }

    private void agregarProducto() {
        try {
            System.out.print("Codigo: ");
            String codigo = sc.nextLine();
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Descripcion: ");
            String desc = sc.nextLine();
            System.out.print("Precio: ");
            double precio = sc.nextDouble();
            System.out.print("Cantidad: ");
            int cantidad = sc.nextInt();
            sc.nextLine();

            if (inventario.agregarProducto(new Producto(codigo, nombre, desc, precio, cantidad))) {
                System.out.println("Producto agregado correctamente");
            } else {
                System.out.println("El producto con ese codigo ya existe");
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Debes ingresar un numero valido en precio o cantidad");
            sc.nextLine();
        }
    }

    private void buscarPorCodigo() {
        System.out.print("Codigo: ");
        String codBuscar = sc.nextLine();
        Producto p1 = inventario.buscarProductoPorCodigo(codBuscar);
        System.out.println(p1 != null ? p1 : "No se encontro producto con ese codigo");
    }

    private void buscarPorNombre() {
        System.out.print("Nombre: ");
        String nomBuscar = sc.nextLine();
        List<Producto> encontrados = inventario.buscarProductoPorNombre(nomBuscar);
        if (encontrados.isEmpty()) {
            System.out.println("No se encontraron productos con ese nombre");
        } else {
            encontrados.forEach(System.out::println);
        }
    }

    private void listarProductos() {
        List<Producto> lista = inventario.listarProductos();
        if (lista.isEmpty()) {
            System.out.println("No hay productos en el inventario");
        } else {
            lista.forEach(System.out::println);
        }
    }

    private void eliminarProducto() {
        System.out.print("Codigo a eliminar: ");
        String codEliminar = sc.nextLine();
        if (inventario.eliminarProducto(codEliminar)) {
            System.out.println("Producto eliminado");
        } else {
            System.out.println("No se encontro producto con ese codigo");
        }
    }
}
