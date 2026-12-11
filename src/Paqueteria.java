import java.util.Scanner;

/*
 * U4: Prueba Práctica - Subida de Notas
 * Autor: Raymond José Escobar Gallego
 * Profesor: Ángel Cardiel
 * 2026-12-11
 * Este Algoritmo calcula el precio de un envío de paquetería e imprime su ticket.
 */

public class Paqueteria {

    public static void main(String[] args) {

        // DECLARACIÓN DE CONSTANTES

        Scanner sc = new Scanner(System.in);
        final double RERCARGO_URGENTE = 6.30;
        final double IVA = 0.21;
        final double SUPLEMENTO_CADIZ = 0;
        final double SUPLEMENTO_PENINSULA = 3.20;
        final double SUPLEMENTO_BALEARES = 9.40;
        final double TARIFA_LIGERO = 4.90;
        final double TARIFA_MEDIO = 7.90;
        final double TARIFA_PESADO = 13.90;
        final double PESO_MINIMO = 1;
        final double PESO_MAXIMO = 20000;
        final double PESO_MAXIMO_LIGERO = 1000;
        final double PESO_MAXIMO_MEDIO = 5000;

        // ENTRADA DE DATOS
        /* El usuario ingresa los datos solicitados por el programa.*/

        System.out.print("Peso del paquete en gramos (Mín. 1 - Máx. 20000): ");
        int pesoPaquete = sc.nextInt();

        System.out.print("Zona de destino (1-3): ");
        int zonaDestino = sc.nextInt();

        System.out.print("Envío urgente (S/N): ");
        char urgente = sc.next().toUpperCase().charAt(0);

        sc.nextLine(); // Almacena el salto de línea almacenado en el buffer.
        System.out.print("Nombre completo de quien lo recibe: ");
        String nombreDestinatario = sc.nextLine().toUpperCase(); // Se transforma el String en mayúsculas.
        sc.close(); // Cierra el Scanner.

        // VALIDACIÓN DE DATOS
        /* El programa revisa que se cumplan los criterios de entrada de datos
           De existir un dato no válido, imprime un mensaje de Error y termina el programa. */

        if (pesoPaquete < PESO_MINIMO || pesoPaquete > PESO_MAXIMO) {
            System.out.println("ERROR: peso no válido");
            System.exit(0);
        }

        if (zonaDestino != 1 && zonaDestino != 2 && zonaDestino != 3) {
            System.out.println("ERROR: zona no válida");
            System.exit(0);
        }

        // CÁLCULO DE TARIFA
        /* Se realizan los cálculos de los importes dependiendo de las
           características del envío (peso, suplemento, urgencia, impuestos).*/

        double tarifaBase;
        if (pesoPaquete <= PESO_MAXIMO_LIGERO) {
            tarifaBase = TARIFA_LIGERO;
        } else if (pesoPaquete <= PESO_MAXIMO_MEDIO) {
            tarifaBase = TARIFA_MEDIO;
        } else {
            tarifaBase = TARIFA_PESADO;
        }

        // Se realiza la asignación del suplemento mediante un Switch.
        double suplemento = switch (zonaDestino) {
            case 1 -> SUPLEMENTO_CADIZ;
            case 2 -> SUPLEMENTO_PENINSULA;
            default -> SUPLEMENTO_BALEARES;
        };

        boolean esUrgente = urgente == 'S';
        // Se emplea un if ternario para aplicar o no el recargo.
        double recargo = esUrgente ? RERCARGO_URGENTE : 0;

        double subtotal = tarifaBase + suplemento + recargo;

        double impuestos = subtotal * IVA;

        double total = subtotal + impuestos;

        // SALIDA DE DATOS
        /* El programa imprime en pantalla usando un formato más ordenado y legible */

        System.out.println("----------- TICKET -----------");
        System.out.printf("Destinatario: %s%n", nombreDestinatario);
        System.out.printf("Peso: %d g%n", pesoPaquete);
        System.out.printf("Zona: %d%n", zonaDestino);
        System.out.printf("%-18s %8.2f EUR%n", "Tarifa base: ", tarifaBase);
        System.out.printf("%-18s %8.2f EUR%n", "Suplemento zona: ", suplemento);
        System.out.printf("%-18s %8.2f EUR%n", "Recargo urgente: ", recargo);
        System.out.printf("%-18s %8.2f EUR%n", "IVA (21 %): ", impuestos, " EUR");
        System.out.printf("%-18s %8.2f EUR%n", "TOTAL: ", total);
    }
}
