package Bucles;

import java.util.Scanner;

/**
 * U5T17: Números crecientes
 * Raymond José Escobar Gallego
 * 2026-12-04
 * Este Algoritmo números lee y acepta únicamente los que sean mayores que el último introducido.
 */

public class Ej17_RaymondEscobar_Bucles {
    public static void main(String[] args) {

        int num, ultimoNum, contador = 0, contadorFallos = 0;
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un número (usa 0 para terminar): ");
        ultimoNum = sc.nextInt();

        while (ultimoNum != 0) {
            System.out.print("Introduce un número que sea mayor que el anterior: ");
            num = sc.nextInt();
            if (num < ultimoNum && num != 0) {
                System.out.println("Se ha cometido un fallo");
                contadorFallos++;
            } else {
                contador++;
            }
            ultimoNum = num;
        }

        System.out.printf("Se han introducido correctamente %d números%n", contador);
        System.out.printf("Se han cometido %d fallos%n", contadorFallos);
        System.out.printf("Total de númeoros introducidos: %d", contador+contadorFallos);
    }
}