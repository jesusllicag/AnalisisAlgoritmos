package Semana8;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class BusquedaExternaPorIndice {

    static String ARCHIVO = "src/Semana8/datos.txt";

    public static int busquedaSecuencial(int[] arreglo, int valorBuscado) {
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] == valorBuscado) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        ArrayList<Integer> listaNumeros = new ArrayList<>();

        // Leer los datos del archivo y guardarlos en una lista
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                listaNumeros.add(Integer.parseInt(linea.trim()));
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
            return;
        }

        // Convertir la lista en un arreglo
        int[] numeros = new int[listaNumeros.size()];
        for (int i = 0; i < listaNumeros.size(); i++) {
            numeros[i] = listaNumeros.get(i);
        }

        // Valor a buscar
        int valor = 7;

        // Búsqueda
        int indice = busquedaSecuencial(numeros, valor);

        // Resultado
        if (indice != -1) {
            System.out.println("El valor " + valor + " se encontró en el índice: " + indice);
        } else {
            System.out.println("El valor " + valor + " no está en el arreglo.");
        }
    }
}