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

public class CentroDeServicio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = 0;

        
        while (T <= 0) {
            System.out.print("Ingrese el numero de tickets (entero > 0): ");
            try {
                T = scanner.nextInt();
                if (T <= 0) {
                    System.out.println("Por favor, ingrese un numero entero mayor que 0.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida. Por favor, ingrese un numero entero.");
                scanner.next(); 
            }
        }

        int conteoA = 0, conteoB = 0, conteoC = 0;
        int conteoPrioridad = 0, conteoC5 = 0;

        
        for (int t = 1; t <= T; t++) {
            char area = ' ';
            boolean prioridad = false;

            
            while (true) {
                System.out.print("Ingrese el area (A, B, C) para el ticket " + t + ": ");
                area = scanner.next().toUpperCase().charAt(0);
                if (area == 'A' || area == 'B' || area == 'C') {
                    break; 
                } else {
                    System.out.println("Entrada invalida. Por favor, ingrese 'A', 'B' o 'C'.");
                }
            }

            
            while (true) {
                System.out.print("Es prioridad? (true/false) para el ticket " + t + ": ");
                try {
                    prioridad = scanner.nextBoolean();
                    break; 
                } catch (InputMismatchException e) {
                    System.out.println("Entrada invalida. Por favor, ingrese 'true' o 'false'.");
                    scanner.next();
                }
            }

            
            String prefijo = "";
            if (prioridad && (area == 'A' || area == 'B')) {
                prefijo = "P-";
                conteoPrioridad++;
            } else if (area == 'C' && t % 5 == 0) {
                prefijo = "C5-";
                conteoC5++;
            } else if (area == 'C' && prioridad && t % 2 == 0) {
                prefijo = "PC-";
                conteoPrioridad++;
            }

            
            if (area == 'A') {
                conteoA++;
            } else if (area == 'B') {
                conteoB++;
            } else if (area == 'C') {
                conteoC++;
            }

            
            System.out.println("Ticket " + t + ": " + prefijo + t);
        }

        
        System.out.println("\nResumen:");
        System.out.println("Cantidad de tickets en area A: " + conteoA);
        System.out.println("Cantidad de tickets en area B: " + conteoB);
        System.out.println("Cantidad de tickets en area C: " + conteoC);
        System.out.println("Cantidad de tickets con prioridad: " + conteoPrioridad);
        System.out.println("Cantidad de tickets 'C5-': " + conteoC5);

        scanner.close();
    }
}
