package Semana13;

import java.util.Scanner;

public class Ejercicio3 {

    public static final int VALOR_MINIMO = 5;
    public static final int VALOR_MAXIMO = 27;

    public static int sumarImpares(int[] arr, int indice) {
        // Caso base 1: si llegamos al final del arreglo
        if (indice >= arr.length) {
            return 0;
        }

        // Caso base 2: si encontramos un número negativo
        if (arr[indice] < 0) {
            return 0;
        }

        int valor = arr[indice];
        int suma = 0;

        if (valor % 2 != 0 && valor >= VALOR_MINIMO && valor <= VALOR_MAXIMO) {
            suma = valor;
        }

        return suma + sumarImpares(arr, indice + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el tamaño del arreglo: ");
        int n = sc.nextInt();

        int[] arreglo = new int[n];
        System.out.println("Ingrese los elementos del arreglo:");
        for (int i = 0; i < n; i++) {
            arreglo[i] = sc.nextInt();
        }

        int resultado = sumarImpares(arreglo, 0);

        System.out.println("La suma de los números impares entre 5 y 27 es: " + resultado);

        sc.close();
    }
}
