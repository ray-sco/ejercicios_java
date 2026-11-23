package Debug;

public class Ejercicio_4 {
    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 0;
        int suma = num1 + num2;
        int resta = num1 - num2;
        int multiplicacion = num1 * num2;
        System.out.println("La suma es: " + suma);
        System.out.println("La resta es: " + resta);
        System.out.println("La multiplicación es: " + multiplicacion);

        if (num2 == 0) {
            System.out.println("No se puede dividir entre 0");
        } else {
            int division = num1 / num2;
            System.out.println("La división es: " + division);
        }
    }
}
