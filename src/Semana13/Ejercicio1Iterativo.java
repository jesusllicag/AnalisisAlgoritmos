package Semana13;

import java.util.Scanner;

public class Ejercicio1Iterativo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la distancia inicial (D) mayor a 0: ");
        double distancia = sc.nextDouble();

        System.out.print("Ingrese la altura del conejo (H) mayor a 0: ");
        double alturaConejo = sc.nextDouble();

        int saltos = 0;

        while (distancia >= 0.8 * alturaConejo) {
            distancia = distancia / 2;
            saltos++;
        }

        System.out.println("El conejo necesita " + saltos + " saltos para alcanzar la zanahoria.");

        sc.close();
    }
}
