package Semana14;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SudokuR3 {

    private static final int GRID_SIZE = 9;
    private static final char[] ROW_LETTERS = {'A','B','C','D','E','F','G','H','I'};

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== BIENVENIDO AL JUEGO DEL SUDOKU ===");
        System.out.println("Selecciona la dificultad:");
        System.out.println("1. Fácil");
        System.out.println("2. Medio");
        System.out.println("3. Difícil");
        System.out.print("Opción: ");

        int opcion = 0;
        try {
            opcion = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida. Se usará dificultad fácil por defecto.");
            opcion = 1;
        }

        String filePath;
        switch (opcion) {
            case 2 -> filePath = "src/Semana14/sudoku_medio.txt";
            case 3 -> filePath = "src/Semana14/sudoku_dificil.txt";
            default -> filePath = "src/Semana14/sudoku_facil.txt";
        }

        int[][] board = loadSudokuFromFile(filePath);
        if (board == null) {
            System.out.println("❌ No se pudo cargar el archivo del Sudoku.");
            return;
        }

        System.out.println("\n=== RESUELVE EL SUDOKU ===");
        System.out.println("Formato: 'número FilaColumna'. Ejemplo: 4 H7");
        System.out.println("Cuando termines, escribe 'fin' para validar tu solución.\n");

        printBoard(board);

        // --- Interacción del jugador ---
        while (true) {
            System.out.print("Ingresa valor y celda (ejemplo: 5 A3) o 'fin': ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("fin")) break;

            String[] parts = input.split("\\s+");
            if (parts.length != 2) {
                System.out.println("Formato inválido. Usa: número letra+número (ejemplo: 4 H7)");
                continue;
            }

            try {
                int value = Integer.parseInt(parts[0]);
                if (value < 1 || value > 9) {
                    System.out.println("El número debe estar entre 1 y 9.");
                    continue;
                }

                String cell = parts[1].toUpperCase();
                char rowLetter = cell.charAt(0);
                int column = Integer.parseInt(cell.substring(1)) - 1;
                int row = getRowIndex(rowLetter);

                if (row == -1 || column < 0 || column >= GRID_SIZE) {
                    System.out.println("Celda fuera de rango. Usa filas A-I y columnas 1-9.");
                    continue;
                }

                if (board[row][column] != 0) {
                    System.out.println("❌ Esa celda ya tiene un número inicial, no puedes cambiarlo.");
                    continue;
                }

                if (!isValidPlacement(board, value, row, column)) {
                    System.out.println("⚠️ Movimiento inválido: el número " + value + " ya está en esa fila, columna o caja.");
                    continue;
                }

                board[row][column] = value;
                printBoard(board);

            } catch (Exception e) {
                System.out.println("Entrada inválida. Ejemplo correcto: 4 H7");
            }
        }

        if (isBoardFull(board) && isBoardValid(board)) {
            System.out.println("🎉 ¡Felicidades! Has resuelto correctamente el Sudoku.");
        } else {
            System.out.println("❌ El Sudoku aún no está completo o tiene errores.");
        }
    }

    // --- Cargar tablero desde archivo ---
    private static int[][] loadSudokuFromFile(String filePath) {
        int[][] board = new int[GRID_SIZE][GRID_SIZE];
        try (Scanner fileScanner = new Scanner(new File(filePath))) {
            for (int i = 0; i < GRID_SIZE; i++) {
                for (int j = 0; j < GRID_SIZE; j++) {
                    if (fileScanner.hasNextInt()) {
                        board[i][j] = fileScanner.nextInt();
                    } else {
                        System.out.println("❌ Archivo con formato incorrecto en línea " + (i + 1));
                        return null;
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("❌ No se encontró el archivo: " + filePath);
            return null;
        }
        return board;
    }

    // --- Métodos de validación del Sudoku ---
    private static boolean isNumberInRow(int[][] board, int number, int row) {
        for (int i = 0; i < GRID_SIZE; i++)
            if (board[row][i] == number) return true;
        return false;
    }

    private static boolean isNumberInColumn(int[][] board, int number, int column) {
        for (int i = 0; i < GRID_SIZE; i++)
            if (board[i][column] == number) return true;
        return false;
    }

    private static boolean isNumberInBox(int[][] board, int number, int row, int column) {
        int localBoxRow = row - row % 3;
        int localBoxColumn = column - column % 3;
        for (int i = localBoxRow; i < localBoxRow + 3; i++)
            for (int j = localBoxColumn; j < localBoxColumn + 3; j++)
                if (board[i][j] == number) return true;
        return false;
    }

    private static boolean isValidPlacement(int[][] board, int number, int row, int column) {
        return !isNumberInRow(board, number, row) &&
                !isNumberInColumn(board, number, column) &&
                !isNumberInBox(board, number, row, column);
    }

    private static boolean isBoardFull(int[][] board) {
        for (int[] row : board)
            for (int cell : row)
                if (cell == 0) return false;
        return true;
    }

    private static boolean isBoardValid(int[][] board) {
        for (int row = 0; row < GRID_SIZE; row++) {
            for (int column = 0; column < GRID_SIZE; column++) {
                int num = board[row][column];
                if (num != 0) {
                    board[row][column] = 0;
                    boolean valid = isValidPlacement(board, num, row, column);
                    board[row][column] = num;
                    if (!valid) return false;
                }
            }
        }
        return true;
    }

    private static int getRowIndex(char letter) {
        for (int i = 0; i < ROW_LETTERS.length; i++)
            if (ROW_LETTERS[i] == letter) return i;
        return -1;
    }

    private static void printBoard(int[][] board) {
        System.out.println("\n   1 2 3 | 4 5 6 | 7 8 9");
        System.out.println("  -----------------------");
        for (int row = 0; row < GRID_SIZE; row++) {
            System.out.print(ROW_LETTERS[row] + " |");
            for (int column = 0; column < GRID_SIZE; column++) {
                if (column % 3 == 0 && column != 0) System.out.print("|");
                int val = board[row][column];
                System.out.print((val == 0 ? " ." : " " + val));
            }
            System.out.println();
            if ((row + 1) % 3 == 0) System.out.println("  -----------------------");
        }
    }
}


