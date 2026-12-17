package Arrays;

import java.util.Scanner;

/**
 * Ejercicio A1: Leer y mostrar
 * Raymond José Escobar Gallego
 * 2026-12-14
 * Este Algoritmo pide diez números reales por teclado,
 * los guarda en un vector y muestra sus valores.
 */

public class Ej1_RaymondEscobar_Arrays {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        final int CANTIDAD_NUMEROS = 10;
        double[] num = new double[CANTIDAD_NUMEROS];

        System.out.println("Introduce diez números naturales: ");

        for (int i = 0; i < CANTIDAD_NUMEROS; i++) {
            num[i] = sc.nextDouble();
        }

        System.out.print("Los números introducidos son: ");
        for (int i = 0; i < CANTIDAD_NUMEROS; i++) {
            System.out.printf("%.2f ", num[i]);
        }

    }
}
