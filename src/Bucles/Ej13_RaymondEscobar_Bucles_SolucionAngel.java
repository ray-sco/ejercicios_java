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

public class Ej13_RaymondEscobar_Bucles_SolucionAngel {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int minimo = 1, maximo = 100, propuesta, intentos = 0;
        char respuesta;

        System.out.println("Piensa un número del 1 al 100 y responde con -, + o =");
        do {
            propuesta = (minimo + maximo) / 2;
            intentos++;
            System.out.print("¿Es " + propuesta + "? ");
            respuesta = entrada.next().charAt(0);

            if (respuesta == '-') {
                maximo = propuesta - 1;     // el número es menor que la propuesta
            } else if (respuesta == '+') {
                minimo = propuesta + 1;     // el número es mayor que la propuesta
            }
        } while (respuesta != '=' && minimo <= maximo);

        if (respuesta == '=') {
            System.out.println("¡Lo he adivinado en " + intentos + " intentos!");
        } else {
            System.out.println("Eso no puede ser: ¿has cambiado de número?");
        }
    }
}
