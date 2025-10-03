/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.codeup.main;

import javax.swing.JOptionPane;
/**
 *
 * @author jesus
 */


public class MenuApp {
    private Inventario inventario;

    public MenuApp() {
        inventario = new Inventario();
    }

    public void mostrarMenu() {
        int opcion;
        do {
            String menu = """
                --- MiniTienda ---
                1. Agregar producto
                2. Listar inventario
                3. Comprar producto
                4. Mostrar estadísticas
                5. Buscar producto
                6. Salir con ticket final
                """;
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida.");
                opcion = 0;
            }

            switch (opcion) {
                case 1 -> {
                    try {
                        String nombre = JOptionPane.showInputDialog("Nombre del producto:");
                        double precio = Double.parseDouble(JOptionPane.showInputDialog("Precio:"));
                        int stock = Integer.parseInt(JOptionPane.showInputDialog("Stock:"));
                        inventario.addProducto(nombre, precio, stock);
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Datos inválidos.");
                    }
                }
                case 2 -> inventario.listarProductos();
                case 3 -> {
                    try {
                        String nombre = JOptionPane.showInputDialog("Producto a comprar:");
                        int cant = Integer.parseInt(JOptionPane.showInputDialog("Cantidad:"));
                        inventario.comprarProducto(nombre, cant);
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Cantidad inválida.");
                    }
                }
                case 4 -> inventario.mostrarEstadisticas();
                case 5 -> {
                    String nombre = JOptionPane.showInputDialog("Nombre a buscar:");
                    inventario.buscarProducto(nombre);
                }
                case 6 -> JOptionPane.showMessageDialog(null, "Gracias por su compra. Saliendo...");
                case 0 -> {} // ignorar si hubo error de parseo
                default -> JOptionPane.showMessageDialog(null, "Opción inválida.");
            }
        } while (opcion != 6);
    }
}
