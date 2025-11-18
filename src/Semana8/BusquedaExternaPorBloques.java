package Semana8;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BusquedaExternaPorBloques {

    static String ARCHIVO = "src/Semana8/datos.txt";

    public static int buscarEnArchivo(int elementoBuscado, int tamBloque) {
        try {
            // Lectura del archivo
            BufferedReader br = new BufferedReader(new FileReader(BusquedaExternaPorBloques.ARCHIVO));
            //Variable auxiliar - linea actual
            String linea;
            //Bloque
            List<Integer> bloque = new ArrayList<>();
            int posicionGlobal = 0;

            while (true) {
                bloque.clear();

                // Leer un bloque del archivo
                for (int i = 0; i < tamBloque && (linea = br.readLine()) != null; i++) {
                    bloque.add(Integer.parseInt(linea));
                }

                if (bloque.isEmpty()) {
                    break; // fin del archivo
                }

                // Revisamos el último elemento del bloque
                int ultimo = bloque.get(bloque.size() - 1);

                if (elementoBuscado <= ultimo) {
                    // Búsqueda secuencial interna en el bloque
                    for (int i = 0; i < bloque.size(); i++) {
                        if (bloque.get(i) == elementoBuscado) {
                            return posicionGlobal + i; // posición en el archivo (0-index)
                        }
                    }
                    return -1; // no encontrado en el bloque
                }

                // Avanzar la posición global
                posicionGlobal += bloque.size();
            }

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
        return -1; // no encontrado
    }

    public static void main(String[] args) {
        int buscado = 35;
        int tamBloque = 4;

        int resultado = buscarEnArchivo(buscado, tamBloque);

        if (resultado != -1) {
            System.out.println("Elemento encontrado en la posición: " + resultado);
        } else {
            System.out.println("Elemento no encontrado en el archivo.");
        }
    }
}
