package Arrays;

import java.util.Scanner;

/**
 * Ejercicio A4: Suma Positivos y Negativos
 * Raymond José Escobar Gallego
 * 2026-12-14
 * Este Algoritmo pide 20 números enteros por teclado,
 * los guarda en un vector y muestra por separado la suma
 * de los positivos y la de los negativos.
 */

public class Ej4_RaymondEscobar_Arrays {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        final int CANTIDAD_NUMEROS = 20;
        int[] num = new int[CANTIDAD_NUMEROS];
        int sumaPositvos = 0, sumaNegativos = 0;

        System.out.println("Introduce veinte números enteros: ");
        for (int i = 0; i < CANTIDAD_NUMEROS; i++) {
            num[i] = sc.nextInt();
            if (num[i] < 0) {
                sumaNegativos += num[i];
                // En este caso el número 0 se toma como un valor positivo.
            } else {
                sumaPositvos += num[i];
            }
        }
        System.out.println("La suma de números positivos es: " + sumaPositvos);
        System.out.println("La suma de números negativos es: " + sumaNegativos);
    }
}
