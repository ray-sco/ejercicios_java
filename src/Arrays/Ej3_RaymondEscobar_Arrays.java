package Arrays;

import java.util.Scanner;

/**
 * Ejercicio A3: Leer y mostrar
 * Raymond José Escobar Gallego
 * 2026-12-14
 * Este Algoritmo pide diez números reales por teclado,
 * los guarda en un vector y lo recorre para encontrar el máximo y el mínimo.
 */

public class Ej3_RaymondEscobar_Arrays {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        final int CANTIDAD_NUMEROS = 10;
        double[] num = new double[CANTIDAD_NUMEROS];
        double menor, mayor;

        System.out.println("Introduce diez números naturales: ");
        for (int i = 0; i < CANTIDAD_NUMEROS; i++) {
            num[i] = sc.nextDouble();
        }

        // Asignamos el primer número introducido como punto de partida para las comparaciones:
        menor = num[0];
        mayor = num[0];

        // Comparamos con el resto de números del vector:
        for (int i = 1; i < CANTIDAD_NUMEROS; i++) {
            menor = Math.min(num[i], menor);
            mayor = Math.max(num[i], mayor);
        }

        System.out.println("El número menor es: " + menor);
        System.out.println("El número mayor es: " + mayor);
    }
}