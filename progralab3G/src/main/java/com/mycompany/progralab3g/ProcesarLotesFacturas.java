/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.progralab3g;

/**
 *
 * @author Martin Montes
 */
import java.util.InputMismatchException;
import java.util.Scanner;

public class ProcesarLotesFacturas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int L = 0;

        
        while (L < 1 || L > 5) {
            System.out.print("Ingrese el numero de lotes (1-5): ");
            try {
                L = scanner.nextInt();
                if (L < 1 || L > 5) {
                    System.out.println("Por favor, ingrese un numero entre 1 y 5.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida. Por favor, ingrese un numero entero.");
                scanner.next(); 
            }
        }

        double totalGeneral = 0.0;
        double totalDescuentosGenerales = 0.0;
        double totalIncrementosGenerales = 0.0;

        
        for (int l = 1; l <= L; l++) {
            int K = -1;

            
            while (K < 0 || K > 10) {
                System.out.print("Ingrese el numero de facturas para el lote " + l + " (0-10): ");
                try {
                    K = scanner.nextInt();
                    if (K < 0 || K > 10) {
                        System.out.println("Por favor, ingrese un numero entre 0 y 10.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Entrada invalida. Por favor, ingrese un numero entero.");
                    scanner.next(); 
                }
            }

            double subtotalLote = 0.0;
            double totalDescuentos = 0.0;
            double totalIncrementos = 0.0;

            
            for (int j = 1; j <= K; j++) {
                double monto = 0.0;
                boolean promo = false;

                
                while (monto <= 0) {
                    System.out.print("Ingrese el monto de la factura " + j + " (double > 0): ");
                    try {
                        monto = scanner.nextDouble();
                        if (monto <= 0) {
                            System.out.println("Por favor, ingrese un monto mayor que 0.");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Entrada invalida. Por favor, ingrese un numero decimal.");
                        scanner.next(); 
                    }
                }

                
                while (true) {
                    System.out.print("Es promocion? (true/false) para la factura " + j + ": ");
                    try {
                        promo = scanner.nextBoolean();
                        break; 
                    } catch (InputMismatchException e) {
                        System.out.println("Entrada invalida. Por favor, ingrese 'true' o 'false'.");
                        scanner.next(); 
                    }
                }

                
                double descuento = 0.0;
                double incremento = 0.0;

                if (promo && monto >= 800) {
                    descuento = monto * 0.09; 
                } else if (!promo && monto >= 500 && monto < 800) {
                    descuento = monto * 0.04; 
                }

                if (monto < 200 && (promo || l % 2 != 0)) {
                    incremento = monto * 0.02; 
                }

                
                double montoFinal = monto - descuento + incremento;
                double impuesto = montoFinal * 0.15; 
                montoFinal += impuesto;

                
                subtotalLote += montoFinal;
                totalDescuentos += descuento;
                totalIncrementos += incremento;

                
                System.out.printf("Factura %d: Monto final: %.2f\n", j, montoFinal);
            }

            
            System.out.printf("\nResumen del lote %d:\n", l);
            System.out.printf("Subtotal del lote: %.2f\n", subtotalLote);
            System.out.printf("Total de descuentos aplicados: %.2f\n", totalDescuentos);
            System.out.printf("Total de incrementos aplicados: %.2f\n", totalIncrementos);

            
            totalGeneral += subtotalLote;
            totalDescuentosGenerales += totalDescuentos;
            totalIncrementosGenerales += totalIncrementos;
        }

       
        System.out.println("\nResumen general:");
        System.out.printf("Total general: %.2f\n", totalGeneral);
        System.out.printf("Total de descuentos generales: %.2f\n", totalDescuentosGenerales);
        System.out.printf("Total de incrementos generales: %.2f\n", totalIncrementosGenerales);

        scanner.close();
    }
}
