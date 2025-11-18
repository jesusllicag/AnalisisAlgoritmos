package Semana13;

import java.util.Scanner;

public class Ejercicio1 {

    public static int calcularSaltos(double distancia, double altura) {
        if (distancia < 0.8 * altura) {
            return 0;
        } else {
            return 1 + calcularSaltos(distancia / 2, altura);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la distancia inicial (D): ");
        double distancia = sc.nextDouble();

        System.out.print("Ingrese la altura del conejo (h): ");
        double altura = sc.nextDouble();

        int saltos = calcularSaltos(distancia, altura);

        System.out.println("El conejo necesita " + saltos + " saltos para alcanzar la zanahoria.");
    }
}
