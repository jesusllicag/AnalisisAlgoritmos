package semana7;

import java.io.IOException;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.util.Map;
import java.util.HashMap;

public class ExceptionExample {

    public static void writeToFile(String filename, Map<Integer, String> content) throws IOException {
        BufferedWriter bw = null;
        try {
            bw = new BufferedWriter(new FileWriter(filename));
            for (Map.Entry<Integer, String> entry : content.entrySet()) {
                bw.write(entry.getValue());
                bw.newLine(); // salto de línea después de cada entrada
            }
            System.out.println("Contenido escrito en " + filename + " exitosamente.");
        } finally {
            if (bw != null) {
                bw.close();
            }
        }
    }

    public static int buscarElemento(String[] arreglo, String elementoBuscado) throws Exception {
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i].equalsIgnoreCase(elementoBuscado)) {
                return i; // encontrado → devuelve el índice
            }
        }
        // si no se encuentra, lanzamos una excepción
        throw new Exception("Elemento '" + elementoBuscado + "' no encontrado en el arreglo.");
    }

    public static void main(String[] args) {
        String filename = "myFile.txt";

        // Creamos un mapa en lugar de un array
        Map<Integer, String> content = new HashMap<>();
        content.put(1, "Doctor");
        content.put(2, "Profesor");
        content.put(3, "Ingeniero");
        content.put(4, "Arquitecto");

        try {
            writeToFile(filename, content);
        } catch (IOException e) {
            System.err.println("Ocurrió un error al escribir en el archivo: " + e.getMessage());
        }
    }
}
