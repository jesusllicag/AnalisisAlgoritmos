package EjerciciosRecursividad;

import java.util.Scanner;

public class Ejercicio5 {

    public static boolean esPrimo(int n) {
        if (n <= 1) { return false; }
        return esPrimoRecursivo(n, n - 1);
    }

    private static boolean esPrimoRecursivo(int n, int i) {

        if (i == 1) { return true; }
        if (n % i == 0) { return false; }
        return esPrimoRecursivo(n, i - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean success = false;

        while (!success) {
            try {
                System.out.print("Ingrese un número entero: ");
                int n = sc.nextInt();
                System.out.println(n + (esPrimo(n)
                    ? " es un número primo ✅"
                    : " no es un número primo ❌"
                ));
                success = true;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
