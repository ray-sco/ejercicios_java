package Arrays;

import java.util.Scanner;

/**
 * Ejercicio: Palíndromos
 * Raymond José Escobar Gallego
 * 2026-12-17
 * Este Algoritmo pide una introducción de texto e indica si es un palíndromo.
 */

public class Ej_Palindromo_RaymondEscobar_Arrays {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce una frase o una palabra: ");
        String texto = sc.nextLine();
        String textoOriginal = texto;

         texto = texto.toUpperCase()
                .replace(" ", "")
                .replace("Á", "A")
                .replace("É", "E")
                .replace("Í", "I")
                .replace("Ó", "O")
                .replace("Ú", "U");

        char[] textoInverso = new char[texto.length()];

        // Creo un array con el texto invertido
        for (int i = 0, j = texto.length(); i < texto.length(); i++, j--) {
            textoInverso[i] = texto.charAt(j - 1);
        }

        /*Compruebo que invierte correctamente
        for (int i = 0; i < textoConvertido.length(); i++){
            System.out.print(textoInverso[i]);
        }*/

        for (int i = 0; i < texto.length() / 2; i++) {
            if (texto.charAt(i) != textoInverso[i]) {
                System.out.println("No es un palíndromo");
                System.exit(0);
            }
        }

        System.out.printf("El texto: \"%s\" es un palíndromo", textoOriginal);

    }
}
