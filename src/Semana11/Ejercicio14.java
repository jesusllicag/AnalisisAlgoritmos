package Semana11;
/**
 * @author mizterfrek
 */
public class Ejercicio14 {

    public static int sumarMenores(int[] arreglo) {
        if (arreglo == null || arreglo.length < 1) {
            throw new IllegalArgumentException("El arreglo debe tener al menos un elemento.");
        }
        // Se inicia la recursión desde el segundo elemento (índice 1)
        return sumarMenoresRec(arreglo, 1, arreglo[0]);
    }

    // Metodo recursivo (Recursividad directa)
    private static int sumarMenoresRec(int[] arreglo, int indice, int primerElemento) {
        if (indice == arreglo.length) {
            return 0;
        }

        if (arreglo[indice] < primerElemento) {
            System.out.println("Numero menor: " + arreglo[indice]);
            return arreglo[indice] + sumarMenoresRec(arreglo, indice + 1, primerElemento);
        } else {
            return sumarMenoresRec(arreglo, indice + 1, primerElemento);
        }
    }

    public static void main(String[] args) {
        int[] numeros = {10, 3, 8, 12, 1, 9};
        System.out.print("Arreglo: ");
        for (int n : numeros) {
            System.out.print(n + " ");
        }
        System.out.println();
        int resultado = sumarMenores(numeros);
        System.out.println("\nPrimer elemento: " + numeros[0]);
        System.out.println("Suma de los elementos menores que " + numeros[0] + " = " + resultado);
    }
}
