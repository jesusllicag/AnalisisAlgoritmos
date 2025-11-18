package Semana14.sudoku;

import java.util.Scanner;

public class SudokuInterfaz {
    private int[][] board;
    private SudokuRules rules;

    public SudokuInterfaz(int[][] board) {
        this.board = board;
        this.rules = new SudokuRules();
    }

    public void startGame() {
        Scanner scanner = new Scanner(System.in);
        boolean finished = false;

        while (!finished) {
            printBoard();

            System.out.print("Ingresa fila (1-9, 0 para salir): ");
            int row = scanner.nextInt() - 1;
            if (row == -1) break;

            System.out.print("Ingresa columna (1-9): ");
            int col = scanner.nextInt() - 1;

            System.out.print("Ingresa número (1-9): ");
            int num = scanner.nextInt();

            if (rules.isValidMove(board, row, col, num)) {
                board[row][col] = num;
                System.out.println("✔ Movimiento válido.");
            } else {
                System.out.println("❌ Movimiento inválido.");
            }

            finished = isBoardFull();
        }

        if (finished) {
            System.out.println("🎉 ¡Felicidades! Has completado el Sudoku.");
        } else {
            System.out.println("Juego terminado.");
        }
    }

    private void printBoard() {
        System.out.println("\n======= TABLERO =======");
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0 && i != 0) System.out.println("-----------------------");
            for (int j = 0; j < 9; j++) {
                if (j % 3 == 0 && j != 0) System.out.print("| ");
                System.out.print(board[i][j] == 0 ? ". " : board[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    private boolean isBoardFull() {
        for (int[] row : board) {
            for (int num : row) {
                if (num == 0) return false;
            }
        }
        return true;
    }
}
