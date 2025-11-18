package EjerciciosRecursividad;

import java.util.Scanner;

public class Ejercicio7 {

    public static long ackermann(long m, long n)
            throws IllegalArgumentException {
        if (m < 0 || n < 0) {
            throw new IllegalArgumentException("Los valores de m y n deben ser no negativos.");
        }

        if (m == 0) { return n + 1; }

        if (n == 0) { return ackermann(m - 1, 1); }

        return ackermann(m - 1, ackermann(m, n - 1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean success = false;

        while (!success) {
            try {
                System.out.print("Ingrese el valor de m (entero no negativo): ");
                long m = sc.nextLong();

                System.out.print("Ingrese el valor de n (entero no negativo): ");
                long n = sc.nextLong();

                long resultado = ackermann(m, n);
                System.out.println("A(" + m + ", " + n + ") = " + resultado);
                success = true;

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (StackOverflowError e) {
                System.out.println("Error: ¡Demasiada recursión! Los valores son demasiado grandes.");
                success = true;
            }
        }
    }
}
