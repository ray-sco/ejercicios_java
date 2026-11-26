package Bucles;

import java.util.Scanner;

/**
 * U5T13: El ordenador adivina
 * Raymond José Escobar Gallego
 * 2026-11-26
 * Este Algoritmo adivina un número pensado por el usuario
 * entre el 1 y el 100: Propone un número y el usuario responde
 * si el suyo es mayor, menor o igual
 */

public class Ej13_RaymondEscobar_Bucles {
    public static void main(String[] args) {

        int numPropuesto, numMin = 1, numMax = 100;
        char respuesta;
        Scanner sc = new Scanner(System.in);

        System.out.println("Piensa en un número...");

        do {
            int contador = 0;
            numPropuesto = (numMin + numMax) / 2;
            System.out.printf("¿Has pensado en el número %d? %n", numPropuesto);
            System.out.print("Indica si tu número es mayor (+), menor (-) o igual (=): ");
            respuesta = sc.next().charAt(0);

            if (respuesta == '+') {
                numMin = numPropuesto + 1;
                contador++;
            } else {
                numMax = numPropuesto;
                contador++;
            }
            if (contador > 7) {
                System.out.println("¿Me intentabas engañar?");
                System.exit(0);
            }
        }
        while (respuesta != '=');
        System.out.println("Genial! He adivinado que tu número es " + numPropuesto);
    }
}