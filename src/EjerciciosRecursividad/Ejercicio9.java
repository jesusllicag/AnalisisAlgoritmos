package EjerciciosRecursividad;

import java.util.Scanner;

public class Ejercicio9 {

    public static int sumarElementos(int[] arreglo, int indice) {
        if (indice == arreglo.length - 1) {
            return arreglo[indice];
        }

        return arreglo[indice] + sumarElementos(arreglo, indice + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de elementos del arreglo (N >= 1): ");
        int n = sc.nextInt();

        if (n < 1) {
            System.out.println("El arreglo debe tener al menos un elemento.");
            return;
        }

        int[] arreglo = new int[n];
        System.out.println("Ingrese los " + n + " elementos del arreglo:");
        for (int i = 0; i < n; i++) {
            System.out.print("Elemento [" + i + "]: ");
            arreglo[i] = sc.nextInt();
        }

        int suma = sumarElementos(arreglo, 0);
        System.out.println("La suma de los elementos del arreglo es: " + suma);
    }
}
