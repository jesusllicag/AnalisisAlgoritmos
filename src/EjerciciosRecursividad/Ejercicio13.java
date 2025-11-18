package EjerciciosRecursividad;

public class Ejercicio13 {

    public static void main(String[] args) {
        int[] arreglo = {2, 4, 6, 3, 5, 4};
        boolean resultado = compararMitades(arreglo);
        System.out.println("¿La suma de las mitades es igual? " + resultado);
    }

    public static boolean compararMitades(int[] arr) {
        int mitad = arr.length / 2;

        int sumaPrimera = sumarRecursivo(arr, 0, mitad - 1);
        int sumaSegunda = sumarRecursivo(arr, mitad, arr.length - 1);

        return sumaPrimera == sumaSegunda;
    }

    private static int sumarRecursivo(int[] arr, int inicio, int fin) {
        if (inicio > fin) {
            return 0;
        }
        return arr[inicio] + sumarRecursivo(arr, inicio + 1, fin);
    }
}
