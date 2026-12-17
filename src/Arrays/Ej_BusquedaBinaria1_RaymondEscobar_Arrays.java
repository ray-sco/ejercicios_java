package Arrays;

import java.util.Scanner;

/**
 * Ejercicio: Búsqueda Binaria
 * Raymond José Escobar Gallego
 * 2026-12-17
 * Este Algoritmo realiza una búsqueda binaria dentro de un Array
 */

public class Ej_BusquedaBinaria1_RaymondEscobar_Arrays {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] elementos = {
                123,
                126,
                145,
                165,
                180,
                201,
                111
        };
        int posicion = -1;

        System.out.print("¿Qué número quieres buscar?: ");
        int buscado = sc.nextInt();

        for (int i = 0; i < elementos.length; i++) {
            if (elementos[i] == buscado) {
                posicion = i;
                break; // Una vez se cumple la condición, se rompe el bucle.
            }
        }

        if (posicion == -1) {
            System.out.println("El número no ha sido encontrado dentro de los elementos");
            System.exit(0);
        }
        /* Tomamos el supuesto en el que el programa no encuentra el número para cerrarlo, de esta forma,
            evitamos meter la lógica dentro de un condicional "else".
        * */

        System.out.printf("El número se encuentra en la posición %d del Array", posicion);

    }
}
