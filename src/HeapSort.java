import java.util.Arrays;

public class HeapSort{

    static void cambiarLugar(int[] arreglo, int a, int b){
        int temp = arreglo[a];
        arreglo[a] = arreglo[b];
        arreglo[b] = temp;
    }

    static void heapify(int arreglo[], int totalElementosArreglo, int indice) {
        int indicePadre = indice;
        int tramaIzq = 2 * indice + 1;
        int tramaDer = 2 * indice + 2;
        if (tramaIzq < totalElementosArreglo && arreglo[tramaIzq] > arreglo[indicePadre]) {
            indicePadre = tramaIzq;
        }
        if (tramaDer < totalElementosArreglo && arreglo[tramaDer] > arreglo[indicePadre]) {
            indicePadre = tramaDer;
        }
        if (indicePadre != indice) {
            cambiarLugar(arreglo, indicePadre, indice);
            heapify(arreglo, totalElementosArreglo, indicePadre); // Llamada Recursiva
        }
    }

    static void heapSort(int arreglo[]) {
        int totalElementosArreglo = arreglo.length;
        for (int i = totalElementosArreglo / 2 - 1; i >= 0; i--) {
            heapify(arreglo, totalElementosArreglo, i);
        }

        for (int i = totalElementosArreglo - 1; i > 0; i--) {
            cambiarLugar(arreglo, i, 0);
            heapify(arreglo, i, 0);
        }
    }

    public static void main(String[] args) {
        int[] arreglo = { 9, 4, 3, 8, 10, 2, 5 };
        heapSort(arreglo);
        System.out.println(Arrays.toString(arreglo));
    }
}