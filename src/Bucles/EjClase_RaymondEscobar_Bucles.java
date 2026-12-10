package Bucles;

import java.util.Scanner;

/**
 * U5T14: Desglose en billetes
 * Raymond José Escobar Gallego
 * 2026-11-27
 * Este Algoritmo pregunta el número de alumnos de una clase y
 * de cada alumno debe preguntar el nombre y la nota de 3 materias:
 * Entornos de Desarrollo, Programación y Base de Datos.
 * De cada alumno queremos saber la nota media y de la clase la nota media.
 */

public class EjClase_RaymondEscobar_Bucles {
    public static void main(String[] args) {

        int numAlumnos, numMaterias;
        String nombreAlumno;
        double notaMateria, sumaNotasAlumno = 0, sumaNotasClase = 0;

        Scanner sc = new Scanner(System.in);

        do {
            System.out.print("Indica el número de alumnos: ");
            numAlumnos = sc.nextInt();
            if (numAlumnos < 1) {
                System.out.println("Los datos introducidos no son válidos");
            }
        } while (numAlumnos < 1);

        do {
            System.out.print("Indica el número de materias: ");
            numMaterias = sc.nextInt();
            if (numMaterias < 1) {
                System.out.println("Los datos introducidos no son válidos");
            }
        } while (numMaterias < 1);

        for (int i = 1; i <= numAlumnos; i++) {
            sc.nextLine();
            System.out.print("Indica el nombre del alumno: ");
            nombreAlumno = sc.nextLine();
            for (int j = 1; j <= numMaterias; j++) {
                System.out.printf("Nota de la materia %d: ", j);
                notaMateria = sc.nextDouble();
                if (notaMateria < 0 || notaMateria > 10) {
                    System.out.println("Nota inválida");
                    j--;
                } else {
                    sumaNotasAlumno += notaMateria;
                }
            }
            System.out.printf("%20s %s es: %.2f%n", "La nota media de", nombreAlumno, sumaNotasAlumno / numMaterias);
            sumaNotasClase += sumaNotasAlumno;
            sumaNotasAlumno = 0;
        }
        System.out.printf("%33s %.2f", "La nota media de la clase es:", sumaNotasClase / (numAlumnos * numMaterias));
    }
}
