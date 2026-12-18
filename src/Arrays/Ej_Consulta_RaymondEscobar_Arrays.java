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
 * 1. Llega nuevo paciente
 * 2. Ver lista de pacientes
 * 3. Atender al siguiente paciente
 * 4. Llega una urgencia
 * 0. Salir
 */

public class Ej_Consulta_RaymondEscobar_Arrays {
    public static void main(String[] args) {

        final int MAX_PACIENTES = 20;
        Scanner sc = new Scanner(System.in);
        int opcion, posicion = 0;
        String volver = "[Presione intro para volver al menú anterior]\n﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌";
        String sinPacientes = "No hay pacientes en espera";
        String enConsulta = "Ninguno";
        String[] registroPaciente = new String[MAX_PACIENTES];

        do {
            System.out.println("╔════════════════════════════════════╗");
            System.out.println("║       CONSULTA DE ODONTOLOGÍA      ║");
            System.out.println("║  Sistema de Registro de Pacientes  ║");
            System.out.println("╚════════════════════════════════════╝");
            System.out.println("Seleccione una opción:");
            System.out.println("    1.- Llega nuevo paciente");
            System.out.println("    2.- Ver lista de pacientes");
            System.out.println("    3.- Atender al siguiente paciente");
            System.out.println("    4.- Entra una Urgencia");
            System.out.println("    0.- Salir");
            System.out.print("    Opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                // Condición de salida del bucle
                case 0 -> {
                }

                // Llega un nuevo paciente
                case 1 -> {
                    if (posicion < 10) {
                        System.out.print("Nombre del nuevo paciente (0 para cancelar): ");
                        registroPaciente[posicion] = sc.nextLine();
                        if (!registroPaciente[posicion].equals("0")) {
                            posicion += 1;
                            System.out.println("Paciente añadido exitosamente.\n");
                        } else {
                            System.out.println("Registro cancelado.");
                        }
                    } else {
                        System.out.println("Se ha alcanzado el límite de pacientes en espera.");
                    }
                    System.out.print(volver);
                    sc.nextLine();
                }

                // Muestra la lista de espera
                case 2 -> {
                    System.out.println("En consulta: " + enConsulta);
                    if (posicion == 0) {
                        System.out.println(sinPacientes);
                    }
                    for (int i = 0; i < posicion; i++) {
                        System.out.printf("Turno %d: %s%n", i + 1, registroPaciente[i]);
                    }
                    System.out.print(volver);
                    sc.nextLine();
                }

                // Atender al siguiente paciente
                case 3 -> {
                    if (posicion > 0) {
                        enConsulta = registroPaciente[0];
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

                // Entra un paciente de Urgencia
                case 4 -> {
                    System.out.print("Nombre del paciente Urgente (0 para cancelar): ");
                    String nombreUrgente = sc.nextLine();
                    nombreUrgente = nombreUrgente+" (⚠\uFE0F Urgente)";

                    if (!nombreUrgente.equals("0")) {
                        for (int i = posicion; i >= 0; i--) {
                            registroPaciente[i + 1] = registroPaciente[i];
                        }
                        registroPaciente[0] = nombreUrgente;
                        posicion += 1;
                        System.out.println("\uD83D\uDEA8 Urgencia añadida con Prioridad.");
                    } else {
                        System.out.println("Registro cancelado.");
                    }
                    System.out.print(volver);
                    sc.nextLine();
                }

                //Mensaje de error si se introduce una opción inválida
                default -> {
                    System.out.println("La opción introducida es inválida");
                    System.out.print(volver);
                    sc.nextLine();
                }
            }
        } while (opcion != 0);

        System.out.println("El programa ha finalizado.");
        System.exit(0);

    }
}
