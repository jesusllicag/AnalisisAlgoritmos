package Semana14.sudoku;

import java.util.Scanner;

public class Menu {

    public String chooseDifficulty() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== SUDOKU ===");
        System.out.println("1. Fácil");
        System.out.println("2. Medio");
        System.out.println("3. Difícil");
        System.out.print("Elige la dificultad: ");
        int choice = scanner.nextInt();

        return switch (choice) {
            case 1 -> "easy";
            case 2 -> "medium";
            case 3 -> "hard";
            default -> {
                System.out.println("Opción inválida. Se cargará el modo fácil.");
                yield "easy";
            }
        };
    }
}

