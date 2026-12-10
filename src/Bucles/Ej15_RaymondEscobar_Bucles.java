package Bucles;

import java.util.Scanner;

/**
 * U5T14: Múltiplos y primos
 * Raymond José Escobar Gallego
 * 2026-12-04
 * Este Algoritmo muestra y cuenta los múltiplos de 3,
 * desde el 1 hasta un número introducido por teclado.
 */

public class Ej15_RaymondEscobar_Bucles {
    public static void main(String[] args) {

        int contador = 0, num_final;
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un número: ");
        num_final = sc.nextInt();

        if (num_final <= 0) {
            System.out.println("El número debe ser positivo");
            System.exit(0);
        }

        for (int i = 3; i<=num_final; i += 3) {
            contador++;
            System.out.print(i+" ");
        };
        System.out.printf("%nHay %d múltiplos de 3", contador);


    }
}