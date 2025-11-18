package Semana11;

import java.util.Scanner;

/**
 * Desarrollar un programa recursivo que permita obtener el
 * resultado entero de dividir dos números usando restas sucesivas.
 *
 * @author mizterfrek
 *
 */
public class Ejercicio3 {

    // Metodo recursivo(Recursividad Directa)
    public static int dividir(int dividendo, int divisor) {
        if (dividendo < divisor) {
            return 0;
        } else {
            int nuevoDividendo = dividendo - divisor;
            return 1 + dividir(nuevoDividendo, divisor);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el dividendo: ");
        int dividendo = sc.nextInt();

        System.out.print("Ingrese el divisor: ");
        int divisor = sc.nextInt();


        if (divisor == 0) { // Validacion: división entre cero
            System.out.println("Error: No se puede dividir entre cero.");
        } else {
            int resultado = dividir(dividendo, divisor);
            System.out.println("El resultado entero de la división es: " + resultado);
        }

        sc.close();
    }
}
