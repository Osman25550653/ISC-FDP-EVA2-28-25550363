/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva2_buscar_28;

import java.util.Scanner;

/**
 *
 * @author osman
 */
public class EVA2_BUSCAR_28 {

    public static void main(String[] args) {
        Scanner captu = new Scanner(System.in);
        int valores[] = new int[10];
        int valor;

        // Llenar el arreglo con valores aleatorios
        for (int i = 0; i < valores.length; i++) {
            valores[i] = (int)(Math.random() * 100);
        }

        // Mostrar los valores generados
        for (int i = 0; i < valores.length; i++) {
            System.out.print("[" + valores[i] + "]");
        }

        System.out.println("");
        System.out.println("Valor a buscar:");
        valor = captu.nextInt();

        // Buscar el valor en el arreglo
        boolean encontrado = false;
        for (int i = 0; i < valores.length; i++) {
            if (valor == valores[i]) {
                System.out.println("¡VALOR ENCONTRADO!");
                System.out.println("POSICIÓN: " + i);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("El valor no se encuentra en el arreglo.");
        }

        captu.close();
        
        
        
        
    }
}
