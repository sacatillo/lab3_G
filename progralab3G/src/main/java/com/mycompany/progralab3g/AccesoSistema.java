/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.progralab3g;

/**
 *
 * @author Martin Montes
 */
import java.util.Scanner;

public class AccesoSistema {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int CLAVE_CORRECTA = 4321; 
        int intentos = 0;
        boolean accesoConcedido = false;

        while (intentos < 3) {
            int claveIngresada = 0;
            boolean entradaValida = false;

            
            while (!entradaValida) {
                System.out.print("Ingrese la clave numerica: ");
                String entrada = scanner.next(); 

                
                if (entrada.matches("\\d+")) { 
                    claveIngresada = Integer.parseInt(entrada); 
                    entradaValida = true; 
                } else {
                    System.out.println("Entrada invalida. Por favor, ingrese solo numeros.");
                }
            }

            
            if (claveIngresada == CLAVE_CORRECTA) {
                accesoConcedido = true;
                break; 
            } else {
                
                if ((claveIngresada % 2 == 0 && CLAVE_CORRECTA % 2 != 0) || 
                    (claveIngresada % 2 != 0 && CLAVE_CORRECTA % 2 == 0)) {
                    System.out.println("Frontera.");
                }

                if (Math.abs(claveIngresada - CLAVE_CORRECTA) <= 50) {
                    System.out.println("Cerca.");
                } else {
                    System.out.println("Lejos.");
                }
            }

            intentos++;
        }

        
        if (accesoConcedido) {
            System.out.println("Acceso concedido.");
        } else {
            System.out.println("Cuenta bloqueada.");
        }

        scanner.close();
    }
}
