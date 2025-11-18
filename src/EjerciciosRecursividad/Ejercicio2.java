package EjerciciosRecursividad;

import java.util.Scanner;

/**
 * @author Jesusamado LLica | u24221245
 */
public class Ejercicio2 {

    // Método recursivo para calcular la potencia
    public static long potencia(int base, int exponente) throws IllegalArgumentException {
        // Validación del exponente
        if (exponente < 0) {
            throw new IllegalArgumentException("El exponente no puede ser negativo.");
        }

        // Caso base: cualquier número elevado a 0 es 1
        if (exponente == 0) {
            return 1;
        }

        // Caso base: cualquier número elevado a 1 es el mismo número
        if (exponente == 1) {
            return base;
        }

        // Caso recursivo: N^p = N * N^(p-1)
        return base * potencia(base, exponente - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean success = false;

        while (!success) {
            try {
                System.out.print("Ingrese la base (entero): ");
                int base = sc.nextInt();

                System.out.print("Ingrese el exponente (entero no negativo): ");
                int exponente = sc.nextInt();

                long resultado = potencia(base, exponente);
                System.out.println(base + " elevado a la " + exponente + " es: " + resultado);
                success = true;

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
