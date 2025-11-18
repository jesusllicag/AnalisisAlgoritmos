package Semana11;
/**
 * @author mizterfrek
 */
public class Ejercicio6 {

    public static int calcularN(int M) {
        // Comenzamos con n = 1 y suma = 1 para que la primera línea sea M=0 suma=1 n=1
        return calcularNRec(M, 1, 1);
    }

    private static int calcularNRec(int M, int suma, int n) {
        // Mostrar el estado actual
        System.out.println("M=" + M + "  suma=" + suma + "  n=" + n);

        // Caso base: si la suma excede M, devolvemos n
        if (suma > M) {
            return n;
        }

        // Llamada recursiva: aumentar n y actualizar suma
        return calcularNRec(M, suma + (n + 1), n + 1);
    }

    public static void main(String[] args) {
        int M = 8; // Puedes cambiar este valor para probar
        System.out.println("Calculando n para M = " + M);
        int n = calcularN(M);
        System.out.println("\nEl menor valor de n tal que la suma excede a M es: " + n);
    }
}
