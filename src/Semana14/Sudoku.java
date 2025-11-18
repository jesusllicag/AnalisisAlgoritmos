package Semana14;

public class Sudoku {

    // Tamaño del tablero de Sudoku
    private static final int GRID_SIZE = 9;

    public static void main(String[] args) {
        // Tablero de ejemplo (0 representa celdas vacías)
        int[][] board = {
                {5, 3, 0, 0, 7, 0, 0, 0, 0},
                {6, 0, 0, 1, 9, 5, 0, 0, 0},
                {0, 9, 8, 0, 0, 0, 0, 6, 0},
                {8, 0, 0, 0, 6, 0, 0, 0, 3},
                {4, 0, 0, 8, 0, 3, 0, 0, 1},
                {7, 0, 0, 0, 2, 0, 0, 0, 6},
                {0, 6, 0, 0, 0, 0, 2, 8, 0},
                {0, 0, 0, 4, 1, 9, 0, 0, 5},
                {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };

        if (solveBoard(board)) {
            System.out.println("Sudoku resuelto con backtracking:");
            printBoard(board);
        } else {
            System.out.println("No existe solución para este Sudoku.");
        }
    }

    // Método principal de backtracking
    private static boolean solveBoard(int[][] board) {
        for (int row = 0; row < GRID_SIZE; row++) {
            for (int column = 0; column < GRID_SIZE; column++) {
                // Encontrar la próxima celda vacía (representada por 0)
                if (board[row][column] == 0) {
                    // Probar números del 1 al 9
                    for (int numberToTry = 1; numberToTry <= GRID_SIZE; numberToTry++) {
                        // Comprobar si el número es válido en la posición actual (Poda)
                        if (isValidPlacement(board, numberToTry, row, column)) {
                            board[row][column] = numberToTry; // Asignar (Probar)

                            // Llamada recursiva: intentar resolver el resto del tablero
                            if (solveBoard(board)) {
                                return true; // Si la recursión encuentra una solución, hemos terminado
                            } else {
                                // BACKTRACKING: si el camino falla, deshacer la asignación
                                board[row][column] = 0;
                            }
                        }
                    }
                    return false; // Si probamos todos los números y ninguno funciona, retrocedemos al nivel anterior
                }
            }
        }
        return true; // Caso base: si no quedan celdas vacías, el tablero está resuelto
    }

    // --- Métodos Auxiliares para las Restricciones ---

    private static boolean isNumberInRow(int[][] board, int number, int row) {
        for (int i = 0; i < GRID_SIZE; i++) {
            if (board[row][i] == number) {
                return true;
            }
        }
        return false;
    }

    private static boolean isNumberInColumn(int[][] board, int number, int column) {
        for (int i = 0; i < GRID_SIZE; i++) {
            if (board[i][column] == number) {
                return true;
            }
        }
        return false;
    }

    private static boolean isNumberInBox(int[][] board, int number, int row, int column) {
        int localBoxRow = row - row % 3;
        int localBoxColumn = column - column % 3;

        for (int i = localBoxRow; i < localBoxRow + 3; i++) {
            for (int j = localBoxColumn; j < localBoxColumn + 3; j++) {
                if (board[i][j] == number) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean isValidPlacement(int[][] board, int number, int row, int column) {
        return !isNumberInRow(board, number, row) &&
                !isNumberInColumn(board, number, column) &&
                !isNumberInBox(board, number, row, column);
    }

    private static void printBoard(int[][] board) {
        for (int row = 0; row < GRID_SIZE; row++) {
            if (row % 3 == 0 && row != 0) {
                System.out.println("-----------------");
            }
            for (int column = 0; column < GRID_SIZE; column++) {
                if (column % 3 == 0 && column != 0) {
                    System.out.print("|");
                }
                System.out.print(board[row][column] + " ");
            }
            System.out.println();
        }
    }
}