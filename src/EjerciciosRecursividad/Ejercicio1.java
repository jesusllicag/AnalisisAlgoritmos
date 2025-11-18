package EjerciciosRecursividad;

import java.util.Scanner;

/**
 * @author Jesusamado LLica | u24221245
 */
public class Ejercicio1 {

    // Método recursivo para calcular el factorial
    public static long factorial(int n) throws IllegalArgumentException{
        // Validacion de argumento
        if (n < 0 || n > 25) {
            throw new IllegalArgumentException("El número no es valido.");
        }

        // Caso base: el factorial de 0 o 1 es 1
        if (n == 0 || n == 1) {
            return 1;
        }

        // Caso recursivo: n! = n * (n-1)!
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        boolean success = false;
        Scanner sc = new Scanner(System.in);

        while (!success) {
            System.out.print("Ingrese un número entero no negativo y menor que 26: ");
            int n = sc.nextInt();
            try {
                long resultado = factorial(n);
                System.out.println("El factorial de " + n + " es: " + resultado);
                success = true;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

    }
}
