package EjerciciosRecursividad;

import java.util.Scanner;
import java.util.Stack;

public class Ejercicio8 {

    public static long ackermann(long m, long n) throws IllegalArgumentException {
        if (m < 0 || n < 0) {
            throw new IllegalArgumentException("Los valores de m y n deben ser no negativos.");
        }

        Stack<Long> stack = new Stack<>();
        stack.push(m);

        while (!stack.isEmpty()) {
            m = stack.pop();

            if (m == 0) { n = n + 1; }
            else if (n == 0) {
                stack.push(m - 1);
                n = 1;
            } else {
                stack.push(m - 1);
                stack.push(m);
                n = n - 1;
            }
        }
        return n;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Ingrese el valor de m (entero no negativo): ");
            long m = sc.nextLong();

            System.out.print("Ingrese el valor de n (entero no negativo): ");
            long n = sc.nextLong();

            long resultado = ackermann(m, n);
            System.out.println("A(" + m + ", " + n + ") = " + resultado);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (StackOverflowError e) {
            System.out.println("Error: ¡Demasiada profundidad de pila simulada!");
        }
    }
}
