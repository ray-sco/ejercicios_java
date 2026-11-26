package Debug;

public class Ejercicio_5A {
    public static void main(String[] args) {
        int numero = 5;
        if (numero % 2 == 0) { // Se añade un '=' para realizar una comprobación lógica en vez de asignar un valor.
            System.out.println("El número es par"); // Se añade el elemento out que falta en la sentencia System.
        } else {
            System.out.println("El número es impar"); // Se intercambia el orden de las salidas para que la lógica sea correcta.
        }
    }
}
