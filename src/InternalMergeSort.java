public class InternalMergeSort {

    // Método principal para llamar al Merge Sort
    public static void mergeSort(int[] array) {
        if (array.length > 1) { // Si el array tiene más de un elemento
            int mid = array.length / 2; // Encuentra el punto medio
            int[] left = new int[mid]; // Crea el sub-array izquierdo
            int[] right = new int[array.length - mid]; // Crea el sub-array derecho
            // Copia los elementos al sub-array izquierdo
            for (int i = 0; i < mid; i++) {
                left[i] = array[i];
            }
            // Copia los elementos al sub-array derecho
            for (int i = mid; i < array.length; i++) {
                right[i - mid] = array[i];
            }
            mergeSort(left); // Llama recursivamente a mergeSort para el sub-array izquierdo
            mergeSort(right); // Llama recursivamente a mergeSort para el sub-array derecho

            merge(array, left, right); // Fusiona los dos sub-arrays ordenados
        }
    }

    // Método para fusionar dos sub-arrays ordenados
    private static void merge(int[] array, int[] left, int[] right) {
        int i = 0, j = 0, k = 0; // Índices para los tres arrays
        // Compara elementos de left y right y los coloca en array en orden
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                array[k++] = left[i++];
            } else {
                array[k++] = right[j++];
            }
        }
        // Copia los elementos restantes de left, si los hay
        while (i < left.length) {
            array[k++] = left[i++];
        }
        // Copia los elementos restantes de right, si los hay
        while (j < right.length) {
            array[k++] = right[j++];
        }
    }

    // Método para imprimir un array (para probar)
    public static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {11, 13, 5, 6, 7, 2, 5};
        System.out.println("Array original:");
        printArray(arr);
        mergeSort(arr); // Llama a la función de ordenamiento
        System.out.println("Array ordenado por mezcla directa:");
        printArray(arr);
    }
}