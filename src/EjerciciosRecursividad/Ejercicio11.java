package EjerciciosRecursividad;

public class Ejercicio11 {

    public static void main(String[] args) {
        int[] arreglo = {5, 8, 3, 10, 6};
        int resultado = sumarMayoresQueUltimo(arreglo);
        System.out.println("La suma de los elementos mayores que el último es: " + resultado);
    }

    public static int sumarMayoresQueUltimo(int[] arr) {
        int ultimo = arr[arr.length - 1];
        return sumarRecursivo(arr, 0, ultimo);
    }

    private static int sumarRecursivo(int[] arr, int indice, int ultimo) {
        if (indice == arr.length - 1) {
            return 0;
        }
        if (arr[indice] > ultimo) {
            return arr[indice] + sumarRecursivo(arr, indice + 1, ultimo);
        } else {
            return sumarRecursivo(arr, indice + 1, ultimo);
        }
    }
}

