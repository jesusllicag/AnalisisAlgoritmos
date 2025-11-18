package EjerciciosRecursividad;

import java.util.Scanner;

public class Ejercicio4 {

    public static int dividir(int dividendo, int divisor)
            throws IllegalArgumentException {

        if (divisor == 0) {
            throw new IllegalArgumentException("No se puede dividir entre cero.");
        }

        if (dividendo < 0 && divisor > 0) { return -dividir(-dividendo, divisor); }

        if (dividendo < 0 && divisor < 0) { return dividir(-dividendo, -divisor); }

        if (dividendo > 0 && divisor < 0) { return -dividir(dividendo, -divisor); }

        if (dividendo < divisor) { return 0; }

        return 1 + dividir(dividendo - divisor, divisor);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean success = false;

        while (!success) {
            try {
                System.out.print("Ingrese el dividendo (entero): ");
                int dividendo = sc.nextInt();

                System.out.print("Ingrese el divisor (entero, distinto de 0): ");
                int divisor = sc.nextInt();

                int resultado = dividir(dividendo, divisor);
                System.out.println(dividendo + " ÷ " + divisor + " = " + resultado);
                success = true;

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
