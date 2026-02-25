package org.example;
import java.util.*;

class Venta {
    String codigo;
    String nombre;
    int cantidad;
    double valorTotal;

    public Venta(String codigo, String nombre, int cantidad, double valorTotal) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.valorTotal = valorTotal;
    }

    @Override
    public String toString() {
        return "Codigo: " + codigo +
                ", Nombre: " + nombre +
                ", Cantidad: " + cantidad +
                ", Total: $" + valorTotal;
    }
}
