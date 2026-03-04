/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cine.java;

import java.util.Scanner;


/**
 *
 * @author DELL
 */
public class CineJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Scanner sc;
        sc = new Scanner(System.in);

        // Crear matriz 3x4
        int[][] asientos = new int[3][4];

        System.out.println("Ingrese fila (0 a 2): ");
        int f = sc.nextInt();

        System.out.println("Ingrese columna (0 a 3): ");
        int c = sc.nextInt();

        // Reservar asiento (sin validación, como el pseudocódigo)
        asientos[f][c] = 1;

        System.out.println("Estado de la sala:");

        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 3; j++) {
                System.out.print(asientos[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
