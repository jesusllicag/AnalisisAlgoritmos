package EjerciciosRecursividad;

public class Ejercicio12 {

    public static void main(String[] args) {
        int[] arreglo = {7, 2, 9, 4, 15, 3};
        int mayor = encontrarMayor(arreglo);
        System.out.println("El elemento mayor del arreglo es: " + mayor);
    }

    public static int encontrarMayor(int[] arr) {
        return encontrarMayorRecursivo(arr, 0, arr[0]);
    }

    private static int encontrarMayorRecursivo(int[] arr, int indice, int mayorActual) {
        if (indice == arr.length) {
            return mayorActual;
        }

        if (arr[indice] > mayorActual) {
            mayorActual = arr[indice];
        }

        return encontrarMayorRecursivo(arr, indice + 1, mayorActual);
    }
}
