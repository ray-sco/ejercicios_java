package Arrays;

import java.util.Scanner;

/**
 * Ejercicio A2: Leer y mostrar
 * Raymond José Escobar Gallego
 * 2026-12-14
 * Este Algoritmo pide diez números reales por teclado,
 * los guarda en un vector y muestra la suma de todos ellos.
 */

public class Ej2_RaymondEscobar_Arrays {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        final int CANTIDAD_NUMEROS = 10;
        double[] num = new double[CANTIDAD_NUMEROS];
        double suma = 0;

        System.out.println("Introduce diez números naturales: ");

        for (int i = 0; i < CANTIDAD_NUMEROS; i++) {
            num[i] = sc.nextDouble();
        }

        for (int i = 0; i < CANTIDAD_NUMEROS; i++) {
            suma += num[i];
        }

        System.out.println("La suma de los números es igual a " + suma);
    }
}
