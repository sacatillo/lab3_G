/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.progralab3g;

/**
 *
 * @author Martin Montes
 */
import java.util.InputMismatchException;
import java.util.Scanner;

public class Tienda {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int totalClientes = 0;
        int totalArticulosVendidos = 0;
        double montoTotalRecaudado = 0.0;

      
        int N = 0;
        while (N <= 0) {
            System.out.print("Ingrese el numero de clientes (entero > 0): ");
            try {
                N = scanner.nextInt();
                if (N <= 0) {
                    System.out.println("Por favor, ingrese un numero entero mayor que 0.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida. Por favor, ingrese un numero entero.");
                scanner.next(); 
            }
        }

       
        for (int i = 1; i <= N; i++) {
            System.out.println("Cliente " + i + ":");
            int M = -1;
            while (M < 0) {
                System.out.print("Ingrese la cantidad de articulos (entero ≥ 0): ");
                try {
                    M = scanner.nextInt();
                    if (M < 0) {
                        System.out.println("Por favor, ingrese un numero entero mayor o igual a 0.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Entrada invalida. Por favor, ingrese un numero entero.");
                    scanner.next(); 
                }
            }

            if (M == 0) {
                System.out.println("El cliente no compra nada.");
                continue; 
            }

           
            char tipoCliente;
            while (true) {
                System.out.print("Ingrese el tipo de cliente F=frecuente N=no lo es  (F/N en mayusculas): ");
                tipoCliente = scanner.next().charAt(0);
                if (tipoCliente == 'F' || tipoCliente == 'N') {
                    break; 
                } else {
                    System.out.println("Entrada invalida. Por favor, ingrese 'F' o 'N' en mayusculas.");
                }
            }

            double subtotal = 0.0;

            
            for (int j = 1; j <= M; j++) {
                double precio = -1;
                int cantidad = 0;

                while (precio <= 0) {
                    System.out.print("Ingrese el precio del articulo " + j + " (double > 0): ");
                    try {
                        precio = scanner.nextDouble();
                        if (precio <= 0) {
                            System.out.println("Por favor, ingrese un precio mayor que 0.");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Entrada invalida. Por favor, ingrese un numero decimal.");
                        scanner.next(); 
                    }
                }

                while (cantidad < 1) {
                    System.out.print("Ingrese la cantidad del articulo " + j + " (entero ≥ 1): ");
                    try {
                        cantidad = scanner.nextInt();
                        if (cantidad < 1) {
                            System.out.println("Por favor, ingrese un numero entero mayor o igual a 1.");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Entrada inválida. Por favor, ingrese un numero entero.");
                        scanner.next(); 
                    }
                }

                subtotal += precio * cantidad;
                totalArticulosVendidos += cantidad;
            }

            
            double descuento = 0.0;
            if (subtotal > 1500 && (M >= 5 || tipoCliente == 'F')) {
                descuento = subtotal * 0.12;
            } else if (subtotal >= 700 && subtotal <= 1500) {
                descuento = subtotal * 0.06;
            }

            double subtotalConDescuento = subtotal - descuento;
            double impuesto = subtotalConDescuento * 0.15;
            double totalAPagar = subtotalConDescuento + impuesto;

            
            System.out.printf("Subtotal: %.2f\n", subtotal);
            System.out.printf("Descuento: %.2f\n", descuento);
            System.out.printf("Impuesto: %.2f\n", impuesto);
            System.out.printf("Total a pagar: %.2f\n", totalAPagar);

            
            montoTotalRecaudado += totalAPagar;
            totalClientes++;
        }

        
        System.out.println("\nResumen del turno:");
        System.out.println("Total de clientes atendidos: " + totalClientes);
        System.out.println("Total de artículos vendidos: " + totalArticulosVendidos);
        System.out.printf("Monto total recaudado: %.2f\n", montoTotalRecaudado);

        scanner.close();
    }
}
