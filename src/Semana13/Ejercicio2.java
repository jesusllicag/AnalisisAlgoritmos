package Semana13;

import java.util.Scanner;

public class Ejercicio2 {

    public static int busquedaBinaria(int[] arr, int buscado) {
        int inicio = 0;
        int fin = arr.length - 1;

        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;

            if (arr[medio] == buscado) {
                return medio; // encontrado
            } else if (arr[medio] < buscado) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        return -1; // no encontrado
    }

    public static boolean estaDuplicado(int[] arr, int posicion, int buscado) {
        boolean izquierda = (posicion > 0 && arr[posicion - 1] == buscado);
        boolean derecha = (posicion < arr.length - 1 && arr[posicion + 1] == buscado);

        return izquierda || derecha;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de elementos: ");
        int n = sc.nextInt();

        int[] codigos = new int[n];
        System.out.println("Ingrese los códigos ordenados (ascendente):");
        for (int i = 0; i < n; i++) {
            codigos[i] = sc.nextInt();
        }

        System.out.print("Ingrese el código a buscar: ");
        int buscado = sc.nextInt();

        int posicion = busquedaBinaria(codigos, buscado);

        if (posicion == -1) {
            System.out.println("El código " + buscado + " no se encuentra en el arreglo.");
        } else {
            System.out.println("El código " + buscado + " fue encontrado en la posición " + posicion + ".");
            if (estaDuplicado(codigos, posicion, buscado)) {
                System.out.println("El código está duplicado.");
            } else {
                System.out.println("El código no está duplicado.");
            }
        }

        sc.close();
    }
}
