package EjerciciosRecursividad;

import java.util.Scanner;

public class Ejercicio3 {

    public static int multiplicar(int a, int b) {
        // Caso base: todo número multiplicado por 0 es 0
        if (b == 0) {
            return 0;
        }

        // Si el segundo número es negativo, invertimos los signos
        if (b < 0) {
            return -multiplicar(a, -b);
        }

        // Caso recursivo: a * b = a + (a * (b - 1))
        return a + multiplicar(a, b - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean success = false;

        while (!success) {
            try {
                System.out.print("Ingrese el primer número (entero): ");
                int a = sc.nextInt();

                System.out.print("Ingrese el segundo número (entero): ");
                int b = sc.nextInt();

                int resultado = multiplicar(a, b);
                System.out.println(a + " x " + b + " = " + resultado);
                success = true;

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
