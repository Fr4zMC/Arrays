package com.mycompany.arreglosjava;

import java.util.Scanner;

public class ArreglosJava {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int[] arreglo1 = new int[5];
        int[] arreglo2 = new int[5];

        int[] suma = new int[5];
        int[] resta = new int[5];
        int[] multiplicacion = new int[5];

        System.out.println("1ER ARREGLO");

        for (int i = 0; i < arreglo1.length; i++) {
            System.out.println("Ingresa el valor [" + i + "]: ");
            arreglo1[i] = teclado.nextInt();
        }

        System.out.println("2DO ARREGLO");

        for (int i = 0; i < arreglo2.length; i++) {
            System.out.println("Ingresa el valor [" + i + "]: ");
            arreglo2[i] = teclado.nextInt();
        }

        for (int i = 0; i < arreglo1.length; i++) {

            suma[i] = arreglo1[i] + arreglo2[i];

            resta[i] = arreglo1[i] - arreglo2[i];

            multiplicacion[i] = arreglo1[i] * arreglo2[i];
        }

        System.out.println("RESULTADOS PIBLE");

        System.out.println("\nPrimer Arreglo:");
        mostrarArreglo(arreglo1);

        System.out.println("\nSegundo Arreglo:");
        mostrarArreglo(arreglo2);

        System.out.println("\nSuma Arreglo:");
        mostrarArreglo(suma);

        System.out.println("\nResta Arreglo:");
        mostrarArreglo(resta);

        System.out.println("\nMultiplicacion Arreglo:");
        mostrarArreglo(multiplicacion);

        teclado.close();
    }

    public static void mostrarArreglo(int[] arreglo) {

        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + "\t");
        }

        System.out.println();
    }
}