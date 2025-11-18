package EjerciciosRecursividad;

import java.util.Scanner;


public class Ejercicio10 {

    public static int sumarDiagonalPrincipal(int[][] matriz, int indice) {
        if (indice == matriz.length - 1) {
            return matriz[indice][indice];
        }

        return matriz[indice][indice] + sumarDiagonalPrincipal(matriz, indice + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el tamaño N de la matriz (N x N): ");
        int n = sc.nextInt();

        if (n < 1) {
            System.out.println("La matriz debe tener al menos tamaño 1x1.");
            return;
        }

        int[][] matriz = new int[n][n];

        System.out.println("Ingrese los elementos de la matriz:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextInt();
            }
        }

        int suma = sumarDiagonalPrincipal(matriz, 0);
        System.out.println("La suma de los elementos de la diagonal principal es: " + suma);
    }
}
