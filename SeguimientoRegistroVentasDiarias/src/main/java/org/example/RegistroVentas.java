package org.example;
import java.util.*;

public class RegistroVentas {

    //Estructuras para evaluar según funcionalidad
    static HashMap<String, Venta> mapaHash = new HashMap<>();
    static LinkedHashMap<String, Venta> mapaLinked = new LinkedHashMap<>();
    static TreeMap<String, Venta> mapaTree = new TreeMap<>();

    public static void main(String[] args) {

        // Registrar ventas
        registrarVenta("P03", "Mouse", 5, 100);
        registrarVenta("P01", "Laptop", 2, 3000);
        registrarVenta("P02", "Teclado", 3, 150);

        // Buscar por código (HashMap)
        System.out.println("Buscar producto P002 (HashMap):");
        System.out.println(mapaHash.get("P02"));

        // Mostrar todas las ventas
        System.out.println("\n Todas las ventas:");
        mostrarTodas();

        // Mostrar ordenadas por código (TreeMap)
        System.out.println("\n Ventas ordenadas por código (TreeMap):");
        mostrarOrdenadas();

        // Mostrar en orden de registro (LinkedHashMap)
        System.out.println("\n Ventas en orden de registro (LinkedHashMap):");
        mostrarOrdenRegistro();
    }

    // Registrar en las 3 estructuras
    public static void registrarVenta(String codigo, String nombre, int cantidad, double valorTotal) {
        Venta v = new Venta(codigo, nombre, cantidad, valorTotal);

        mapaHash.put(codigo, v);
        mapaLinked.put(codigo, v);
        mapaTree.put(codigo, v);
    }

    // Mostrar todas (HashMap)
    public static void mostrarTodas() {
        for (Venta v : mapaHash.values()) {
            System.out.println(v);
        }
    }

    // Mostrar ordenadas por código
    public static void mostrarOrdenadas() {
        for (Venta v : mapaTree.values()) {
            System.out.println(v);
        }
    }

    // Mostrar en orden de registro
    public static void mostrarOrdenRegistro() {
        for (Venta v : mapaLinked.values()) {
            System.out.println(v);
        }
    }
}
