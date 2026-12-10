package Bucles;

import java.util.Scanner;

/**
 * U5T16: Múltiplos y primos
 * Raymond José Escobar Gallego
 * 2026-12-04
 * Este Algoritmo pide un número positivo e indica si es primo o no.
 */

public class Ej16_RaymondEscobar_Bucles {
    public static void main(String[] args) {

        int num;
        boolean esPrimo;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.print("Introduce un número entero positivo: ");
            num = sc.nextInt();
        } while (num <= 0);

        esPrimo = num > 1;

        /* Si un número tiene algún divisor distinto de 1 y de sí mismo
         * debe ser un número igual o menor a su raíz cuadrada. Esto evita
         * tener que realizar bucles adicionales innecesarios.
        */

        for (int i = 2; i <= Math.sqrt(num) && esPrimo; i++) {
            if (num % i == 0) {
                esPrimo = false;
            }
        }
        System.out.println(esPrimo ? num + " es primo" : num + " no es primo");
    }
}