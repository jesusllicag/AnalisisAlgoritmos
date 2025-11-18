package semana7;

public class BusquedaSecuencial {

    /**
     * Implementa la búsqueda secuencial en un arreglo de Strings.
     *
     * @param arreglo El arreglo en el que se busca.
     * @param elementoBuscado El valor a encontrar.
     * @return El índice del elemento si se encuentra.
     * @throws Exception si no se encuentra el elemento en el arreglo.
     */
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
        String[] profesiones = {"Doctor", "Profesor", "Ingeniero", "Arquitecto"};

        String profesionBuscada = "asd";
        try {
            int indice1 = buscarElemento(profesiones, profesionBuscada);
            System.out.println("La profesión '" + profesionBuscada + "' se encontró en la posición: " + indice1);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
