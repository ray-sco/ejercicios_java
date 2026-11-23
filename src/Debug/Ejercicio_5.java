package Debug;

public class Ejercicio_5 {
    public static void main(String[] args) {
        int numero = 5;
        if (numero % 2 == 0) { // Se añade un '=' para realizar comprobación lógica en vez de asignar valor.
            System.out.println("El número es par"); // Se añade el elemento out a la sentencia
        } else {
            System.out.println("El número es impar"); // Se intercambia el orden de las salidas para que la lógica sea correcta
        }
    }
}
