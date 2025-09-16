/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareasemana13;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
/**
 *
 * @author dcobo
 */
public class TareaSemana13 {

    public static void main(String[] args) {
           Scanner sc = new Scanner(System.in);
           List<Double> carrito = new ArrayList<>();
           boolean salir = false;

        while (!salir) {
            mostrarMenu();
            int opcion = leerOpcion(sc);
            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el precio del producto: ");
                    double precio = leerPrecio(sc);
                    agregarProducto(carrito, precio);
                    System.out.println("Producto agregado.\n");
                    break;
                case 2:
                    if (carrito.isEmpty()) {
                        System.out.println("El carrito esta vacio. Agregue productos\n");
                    } else {
                        pagar(carrito, sc);
                    }
                    break;
                case 3:
                    salir = true;
                    System.out.println("Gracias por su visita");
                    break;
                default:
                    System.out.println("Opción invalida. Intente de nuevo.\n");
            }
        }
        sc.close();
    }
    static void mostrarMenu() {
        
        System.out.println("Menu:");
        System.out.println("1. Agregar producto");
        System.out.println("2. Pagar");
        System.out.println("3. Salir");
        System.out.print("SELECCIONE UNA OPCION: ");
        
    }
    static int leerOpcion(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Entrada invalida. Ingrese un numero: ");
            sc.next();
        }
        return sc.nextInt();
    }
    static double leerPrecio(Scanner sc) {
        while (!sc.hasNextDouble()) {
            System.out.print("Precio invalido. Ingrese un numero valido: ");
            sc.next();
        }

        double precio = sc.nextDouble();
        if (precio < 0) {
            System.out.print("El precio no puede ser negativo. Ingrese un precio válido: ");
            return leerPrecio(sc);
        }
        return precio;
    }
static void agregarProducto(List<Double> carrito, double precio) {
        carrito.add(precio);
    }
static double total(double base, double imp) {
            return base + imp;
    }
    static void confirmarCompra(String correo, double total) {
        System.out.println("\n--- Reporte de compra ---");
        System.out.println("Correo de confirmación: " + correo);
        System.out.printf("Total a pagar: $%.2f\n", total);
        System.out.println("Gracias por su compra.\n");
    }
    static void pagar(List<Double> carrito, Scanner sc) {
        double suma = 0;
        for (double precio : carrito) {
            suma += precio;
        }
        final double impuesto = 0.15 * suma; // 15% de impuesto
        double totalPagar = total(suma, impuesto);
        System.out.printf("Subtotal: $%.2f\n", suma);
        System.out.printf("Impuesto (15%%): $%.2f\n", impuesto);
        System.out.printf("Total a pagar: $%.2f\n", totalPagar);
        System.out.print("Ingrese su correo para enviar la confirmación: ");
        sc.nextLine(); // limpiar buffer
        String correo = sc.nextLine();
        confirmarCompra(correo, totalPagar);
        carrito.clear(); // vaciar carrito 
    }
    }