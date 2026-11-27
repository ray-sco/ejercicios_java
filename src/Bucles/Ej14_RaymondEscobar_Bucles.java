package Bucles;

import java.util.Scanner;

/**
 * U5T14: Desglose en billetes
 * Raymond José Escobar Gallego
 * 2026-11-27
 * Este Algoritmo recibe una cantidad de euros introducida por el usuario
 * (múltiplo de 5) y muestra cuántos billetes se requieren de cada tipo
 * para alcanzar dicha cantidad, usando el número mínimo de billetes.
 */

public class Ej14_RaymondEscobar_Bucles {
    public static void main(String[] args) {

        int cantidadUsuario, tipoBillete = 500, numBilletes, resto;
        Scanner sc = new Scanner(System.in);

        // Capta la información introducida pro teclado
        do {
            System.out.print("Indique la cantidad de euros (que sea múltiplo de 5): ");
            cantidadUsuario = sc.nextInt();

            // Valida que la información sea correcta y repite el bucle en caso de no serlo.
            if (cantidadUsuario < 5 || cantidadUsuario % 5 != 0) {
                System.out.println("El valor introducido no es válido, inténtelo nuevamente.");
            }
        } while (cantidadUsuario < 5 || cantidadUsuario % 5 != 0);

        // Una vez tenemos un valor válido, asignamos la cantidad del usuario al resto.
        resto = cantidadUsuario;

        //Abrimos el bucle hasta que el resto llegue a cero.
        while (resto != 0) {
            //Calculamos cuántos billetes caben en la cantidad de euros y los imprimimos en pantalla.
            numBilletes = resto / tipoBillete;

            if (numBilletes > 0) {
                System.out.printf("Billetes de %d: %d.%n", tipoBillete, numBilletes);
                //Actualizamos el valor del resto, con lo que sobra al descontar el tipo de billetes.
                resto = cantidadUsuario % tipoBillete;
            }

            //Bajamos la denominación del billete
            tipoBillete = switch (tipoBillete) {
                case 500 -> 200;
                case 200 -> 100;
                case 100 -> 50;
                case 50 -> 20;
                case 20 -> 10;
                default -> 5;
            };
        }
    }
}