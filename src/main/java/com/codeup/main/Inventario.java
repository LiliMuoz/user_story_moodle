/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.codeup.main;

import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.HashMap;

public class Inventario {
    private ArrayList<String> nombres;
    private double[] precios;
    private HashMap<String, Integer> stockMap;

    public Inventario() {
        nombres = new ArrayList<>();
        precios = new double[0];
        stockMap = new HashMap<>();
    }

    public void addProducto(String nombre, double precio, int stock) {
        if (nombres.contains(nombre)) {
            JOptionPane.showMessageDialog(null, "El producto ya existe.");
            return;
        }
        nombres.add(nombre);

        // Redimensionar array de precios
        double[] nuevosPrecios = new double[precios.length + 1];
        System.arraycopy(precios, 0, nuevosPrecios, 0, precios.length);
        nuevosPrecios[precios.length] = precio;
        precios = nuevosPrecios;

        stockMap.put(nombre, stock);
        JOptionPane.showMessageDialog(null, "Producto agregado correctamente.");
    }

    public void listarProductos() {
        if (nombres.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Inventario vacío.");
            return;
        }
        StringBuilder sb = new StringBuilder("INVENTARIO:\n");
        for (int i = 0; i < nombres.size(); i++) {
            sb.append(nombres.get(i))
              .append(" | Precio: $").append(precios[i])
              .append(" | Stock: ").append(stockMap.get(nombres.get(i)))
              .append("\n");
        }
        
        JOptionPane.showMessageDialog(null, sb.toString());
    }

    public void comprarProducto(String nombre, int cantidad) {
        if (!stockMap.containsKey(nombre)) {
            JOptionPane.showMessageDialog(null, "El producto no existe.");
            return;
        }
        int stock = stockMap.get(nombre);
        if (cantidad > stock) {
            JOptionPane.showMessageDialog(null, "Stock insuficiente.");
            return;
        }
        stockMap.put(nombre, stock - cantidad);
        JOptionPane.showMessageDialog(null, "Compra realizada: " + cantidad + " de " + nombre);
    }

    public void mostrarEstadisticas() {
        if (nombres.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos registrados.");
            return;
        }
        double min = precios[0], max = precios[0];
        String prodMin = nombres.get(0), prodMax = nombres.get(0);

        for (int i = 1; i < precios.length; i++) {
            if (precios[i] < min) {
                min = precios[i];
                prodMin = nombres.get(i);
            }
            if (precios[i] > max) {
                max = precios[i];
                prodMax = nombres.get(i);
            }
        }

        JOptionPane.showMessageDialog(null, 
            "Producto más barato: " + prodMin + " ($" + min + ")\n" +
            "Producto más caro: " + prodMax + " ($" + max + ")");
    }

    public void buscarProducto(String nombre) {
        for (String n : nombres) {
            if (n.equalsIgnoreCase(nombre)) {
                JOptionPane.showMessageDialog(null, 
                    "Encontrado: " + n + 
                    " | Precio: $" + precios[nombres.indexOf(n)] +
                    " | Stock: " + stockMap.get(n));
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Producto no encontrado.");
    }
}
