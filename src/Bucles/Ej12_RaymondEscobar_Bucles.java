package Bucles;

import java.util.Scanner;

/**
 * U5T12: Potencia sin Pow
 * Raymond José Escobar Gallego
 * 2026-11-26
 * Este Algoritmo calcula A elevado a B sin usar Math.pow,
 * siendo A un número real y B un entero introducidos
 * por teclado, y muestra el resultado
 */

public class Ej12_RaymondEscobar_Bucles {
    public static void main(String[] args) {

        double base, potencia = 1;
        int exponente, repeticiones;
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce la base: ");
        base = sc.nextDouble();
        System.out.print("Introduce el exponente: ");
        exponente = sc.nextInt();
        repeticiones = Math.abs(exponente);

        for (int i = 1; i <= repeticiones; i++) {
            potencia *= base;
        }

        System.out.println(exponente >= 0 ? potencia : 1 / potencia);
    }
}
