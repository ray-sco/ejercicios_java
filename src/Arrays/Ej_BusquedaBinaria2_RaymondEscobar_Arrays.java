package Arrays;

import java.util.Scanner;

/**
 * Ejercicio: Búsqueda Binaria
 * Raymond José Escobar Gallego
 * 2026-12-17
 * Este Algoritmo realiza una búsqueda binaria dentro de un Array
 */

public class Ej_BusquedaBinaria2_RaymondEscobar_Arrays {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] elementos = {
                123,
                126,
                145,
                165,
                180,
                201,
                111,
                123,
                200,
                201,
                123,
                199,
                150,
        };
        int[] posicion;
        int vecesEncontrado = 0;

        System.out.print("¿Qué número quieres buscar?: ");
        int buscado = sc.nextInt();

        for (int i = 0; i < elementos.length; i++) {
            if (elementos[i] == buscado) {
                vecesEncontrado += 1;
            }
        }

/* COMPLETAR

        posicion = new int[vecesEncontrado];

        for ()
        posicion[i] = i;

        System.out.println(vecesEncontrado);

        System.out.printf("El número se encuentra en la posición %d del Array", posicion);
 */
    }
}
