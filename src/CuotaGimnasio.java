import java.util.Scanner;

/**
 * U4: Prueba Práctica - Versión B
 * Alumno: Raymond José Escobar Gallego
 * Profesor: Ángel Cardiel
 * 2026-12-01
 * Este Algoritmo calcula lo que cuesta la cuota del gimnasio.
 */

public class CuotaGimnasio {
    public static void main(String[] args) {

        final int PLAN_MENSUAL = 1, PLAN_TRIMESTRAL = 3, PLAN_ANUAL = 12, CUOTA_JOVEN = 20, CUOTA_ADULTO = 35, CUOTA_MAYOR = 18;
        final double PORCENTAJE = 0.05;

        String nombreSocio;
        int edadSocio, cuota, importe, cantidadMeses;
        double descuento, total;
        char plan, domiciliado;
        boolean estaDomiciliado;
        Scanner sc = new Scanner(System.in);

        System.out.print("Indica el nombre del socio: ");
        nombreSocio = sc.nextLine();

        System.out.print("Indica la edad del socio: ");
        edadSocio = sc.nextInt();

        System.out.print("Indica el tipo de plan (M = mensual, T = trimestral, A = anual): ");
        plan = sc.next().toUpperCase().charAt(0);

        System.out.print("Indica si el pago se encuentra domiciliado (S = sí): ");
        domiciliado = sc.next().toUpperCase().charAt(0);

        if (plan != 'M' && plan != 'T' && plan != 'A') {
            System.out.println("Plan no válido");
            System.exit(0);
        }

        if (edadSocio < 14 || edadSocio > 99) {
            System.out.println("Edad no válida");
            System.exit(0);
        }

        if (edadSocio <= 25) {
            cuota = CUOTA_JOVEN;
        } else if (edadSocio <= 64) {
            cuota = CUOTA_ADULTO;
        } else {
            cuota = CUOTA_MAYOR;
        }

        cantidadMeses = switch (plan) {
            case 'M' -> PLAN_MENSUAL;
            case 'T' -> PLAN_TRIMESTRAL;
            default -> PLAN_ANUAL;
        };

        importe = cantidadMeses * cuota;

        estaDomiciliado = domiciliado == 'S';

        descuento = estaDomiciliado ? importe * PORCENTAJE : 0;
        total = importe - descuento;

        System.out.printf("Cuota de: %s (plan %s)%n", nombreSocio, plan);
        System.out.printf("%-16s%8d %n", "Cuota mensual:", cuota);
        System.out.printf("%-16s%8d%n", "Meses:", cantidadMeses);
        System.out.printf("%-16s%8d €%n", "Importe:", importe);
        System.out.printf("%-16s%8.2f €%n", "Descuento:", descuento);
        System.out.printf("%-16s%8.2f €%n", "TOTAL:", total);

    }

}
