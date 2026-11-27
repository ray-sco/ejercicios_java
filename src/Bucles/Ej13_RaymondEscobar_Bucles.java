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

        final int MAX_INTENTOS = 7;
        int numPropuesto, numMin = 1, numMax = 100, contador = 0;
        char respuesta;
        Scanner sc = new Scanner(System.in);

        System.out.printf("Piensa en un número del %d al %d...%n", numMin, numMax);

        do {
            ;
            numPropuesto = (numMin + numMax) / 2;
            System.out.printf("¿Has pensado en el número %d? %n", numPropuesto);
            System.out.print("Indica si tu número es mayor (+), menor (-) o igual (=): ");
            respuesta = sc.next().charAt(0);

            if (respuesta == '+') {
                numMin = numPropuesto + 1;
                contador++;
            } else {
                numMax = numPropuesto - 1;
                contador++;
            }
            //  Otra alternativa: Saca al usuario del programa si miente en la respuesta,
            //  permite cambiar el rango de números mínimos y máximos, prescindiendo de un valor de intentos máximos (7),
            //  ya que si el numMax es, por ejemplo 400, se requerirían más de 7 intentos.
            //  if (numPropuesto == 1 && respuesta == '-' || numPropuesto == 400 && respuesta == '+') {
            if (contador == MAX_INTENTOS && respuesta != '=') {
                System.out.println("Parece que haces trampa, ¿me intentas engañar?");
                System.exit(0);
            }
        }
        while (respuesta != '=');
        System.out.printf("Genial! He adivinado que tu número es %d, en el %dº intento.", numPropuesto, contador);
    }
}