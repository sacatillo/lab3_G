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

public class FabricaPiezas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int R = 0, C = 0;

        // Leer R con validación
        while (R < 1 || R > 12) {
            System.out.print("Ingrese el numero de filas (1-12): ");
            try {
                R = scanner.nextInt();
                if (R < 1 || R > 12) {
                    System.out.println("Por favor, ingrese un numero entre 1 y 12.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida. Por favor, ingrese un numero que se le indica.");
                scanner.next(); 
            }
        }

        
        while (C < 1 || C > 12) {
            System.out.print("Ingrese el numero de columnas (1-12): ");
            try {
                C = scanner.nextInt();
                if (C < 1 || C > 12) {
                    System.out.println("Por favor, ingrese un numero entre 1 y 12.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida. Por favor, ingrese un numero que se indica.");
                scanner.next(); 
            }
        }

        int conteoOK = 0;
        int conteoREV = 0;

        
        System.out.println("\nTabla de indicadores:");
        for (int fila = 1; fila <= R; fila++) {
            for (int columna = 1; columna <= C; columna++) {
                String indicador;

                if ((fila * columna) % 4 == 0) {
                    indicador = "OK";
                    conteoOK++;
                } else if ((fila * columna) % 3 == 0) {
                    indicador = "REV";
                    conteoREV++;
                } else {
                    indicador = "--";
                }

                
                System.out.printf("%-5s ", indicador);
            }
            System.out.println(); 
        }

        
        System.out.println("\nConteo de indicadores:");
        System.out.println("OK: " + conteoOK);
        System.out.println("REV: " + conteoREV);

        scanner.close();
    }
}
