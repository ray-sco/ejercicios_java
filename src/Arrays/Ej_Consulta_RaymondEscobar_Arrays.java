package Arrays;

import java.util.Scanner;

/**
 * Ejercicio: Consulta Médica
 * Raymond José Escobar Gallego
 * 2026-12-17
 * Este Algoritmo lleva el registro de usuarios que asisten a una Consulta Médica,
 * Va añadiendo usuarios a una lista en orden de llegada y los saca de la lista
 * si han pasado a consulta. También añade las urgencias a la primera posición de la lista,
 * muestra la lista de espera y sale del programa a petición del usuario.
 * Opciones del programa:
 * 1. PASA EL SIGUIENTE EN LA LISTA
 * 2. LLEGA UNA NUEVA PERSONA
 * 3. MUESTRA LA LISTA DE ESPERA
 * 4. ENTRA ALGUIEN DE URGENCIA
 * 5. SALIR
 */

public class Ej_Consulta_RaymondEscobar_Arrays {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion, posicion = 0;
        String volver = "[Presione intro para volver al menú anterior]";
        String sinPacientes = "No hay pacientes en espera";
        String[] registroPaciente = new String[10];

        do {
            System.out.println("╔══════════════════════════════════╗");
            System.out.println("║ Sistema de Registro de Pacientes ║");
            System.out.println("╚══════════════════════════════════╝");
            System.out.println("Seleccione una opción:");
            System.out.println("    1.- Pasa el siguiente en la lista");
            System.out.println("    2.- Llega un nuevo paciente");
            System.out.println("    3.- Muestra la lista de espera");
            System.out.println("    4.- Entra un paciente de Urgencia");
            System.out.println("    5.- Salir");
            System.out.print("    Opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                // Pasa el siguiente en la lista
                case 1 -> {
                    if (posicion != 0) {
                        System.out.printf("Pasa %s a Consulta.%n", registroPaciente[0]);
                        for (int i = 0; i < posicion; i++) {
                            registroPaciente[i] = registroPaciente[i + 1];
                        }
                        posicion -= 1;
                    } else {
                        System.out.println(sinPacientes);
                    }
                    System.out.print(volver);
                    sc.nextLine();
                }

                // Llega un nuevo paciente
                case 2 -> {
                    System.out.print("Nombre del nuevo paciente (0 para cancelar): ");
                    registroPaciente[posicion] = sc.nextLine();
                    if (!registroPaciente[posicion].equals("0")) {
                        posicion += 1;
                        System.out.println("Paciente añadido exitosamente.");
                    } else {
                        System.out.println("Registro cancelado.");
                    }
                    System.out.print(volver);
                    sc.nextLine();
                }

                // Muestra la lista de espera
                case 3 -> {
                    if (posicion == 0) {
                        System.out.println(sinPacientes);
                    }
                    for (int i = 0; i < posicion; i++) {
                        System.out.printf("Paciente %d: %s%n", i + 1, registroPaciente[i]);
                    }
                    System.out.print(volver);
                    sc.nextLine();
                }

                // Entra un paciente de Urgencia
                case 4 -> {
                    System.out.print("Nombre del paciente Urgente (0 para cancelar): ");
                    String nombreUrgente = sc.nextLine();

                    if (!nombreUrgente.equals("0")) {
                        for (int i = posicion; i >= 0; i--) {
                            registroPaciente[i + 1] = registroPaciente[i];
                        }
                        registroPaciente[0] = nombreUrgente;
                        posicion += 1;
                        System.out.println("Urgencia añadida con Prioridad.");
                    }else {
                        System.out.println("Registro cancelado.");
                    }
                    System.out.print(volver);
                    sc.nextLine();
                }

                // Condición de salida del bucle
                case 5 -> {
                }

                //Mensaje de error si se introduce una opción inválida
                default -> {
                    System.out.println("La opción introducida es inválida");
                    System.out.print(volver);
                    sc.nextLine();
                }
            }

        } while (opcion != 5);

        System.out.println("El programa ha finalizado.");
        System.exit(0);

    }
}
