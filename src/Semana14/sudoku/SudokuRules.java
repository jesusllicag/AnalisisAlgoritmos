package Semana14.sudoku;

public class SudokuRules {

    public boolean isValidMove(int[][] board, int row, int col, int num) {
        // Verificar fila
        for (int x = 0; x < 9; x++) {
            if (board[row][x] == num) return false;
        }

        // Verificar columna
        for (int x = 0; x < 9; x++) {
            if (board[x][col] == num) return false;
        }

        // Verificar subcuadro 3x3
        int startRow = row - row % 3;
        int startCol = col - col % 3;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i + startRow][j + startCol] == num) return false;
            }
        }

        return true;
    }
}
