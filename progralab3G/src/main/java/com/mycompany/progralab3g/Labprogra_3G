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

public class CatalogoCodigos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int inicio = 0, fin = 0;

        
        while (true) {
            System.out.print("Ingrese el rango de codigos (inicio y fin, inicio <= fin, 1-9999): ");
            try {
                inicio = scanner.nextInt();
                fin = scanner.nextInt();
                if (inicio >= 1 && fin <= 9999 && inicio <= fin) {
                    break; 
                } else {
                    System.out.println("Entrada invalida. Asegurese de que 1 <= inicio <= fin <= 9999.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida. Por favor, ingrese numeros enteros.");
                scanner.next(); 
            }
        }

        int N = 0;

        
        while (N < 2 || N > 6) {
            System.out.print("Ingrese el numero de columnas (2-6): ");
            try {
                N = scanner.nextInt();
                if (N < 2 || N > 6) {
                    System.out.println("Por favor, ingrese un numero entre 2 y 6.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida. Por favor, ingrese un numero entero.");
                scanner.next(); 
            }
        }

        
        int totalCodigos = fin - inicio + 1;
        int filas = (int) Math.ceil((double) totalCodigos / N); 

        
        System.out.println("\nCatalogo de Codigos:");
        for (int fila = 0; fila < filas; fila++) {
            for (int columna = 0; columna < N; columna++) {
                int codigoIndex = fila + columna * filas; 
                int codigo = inicio + codigoIndex; 

                
                if (codigo <= fin) {
                    
                    String marca = (codigo % 7 == 0 || codigo % 10 == 3) ? "*" : "";
                    System.out.printf("%-6s ", codigo + marca); 
                }
            }
            System.out.println(); 
        }

        scanner.close();
    }
}
