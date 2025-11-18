package Semana14.damas;

import java.util.ArrayList;
import java.util.List;

public class ChineseCheckersBacktracking {

    // Tablero simplificado (X = vacío, P = Pieza del jugador, O = Otra pieza a saltar)
    static char[][] board = {
            {'X', 'O', 'X', 'O', 'X'},
            {'O', 'P', 'O', 'X', 'O'}, // Nuestra ficha 'P' comienza en (1, 1)
            {'X', 'O', 'X', 'O', 'X'},
            {'O', 'X', 'O', 'X', 'O'},
            {'X', 'O', 'X', 'O', 'X'}
    };
    static int boardSize = 5;
    static List<String> bestPath = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("Buscando la secuencia de saltos más larga para la pieza en (1, 1):");
        List<String> currentPath = new ArrayList<>();
        findLongestJumpPath(1, 1, currentPath);

        if (bestPath.isEmpty()) {
            System.out.println("No se encontraron rutas de salto.");
        } else {
            System.out.println("Ruta de salto más larga encontrada (Longitud: " + bestPath.size() + " saltos):");
            for (String move : bestPath) {
                System.out.println(move);
            }
        }
    }

    /**
     * Función recursiva de backtracking para encontrar la ruta de salto más larga.
     */
    public static void findLongestJumpPath(int row, int col, List<String> currentPath) {
        // Actualizar la mejor ruta encontrada hasta ahora si la actual es más larga
        if (currentPath.size() > bestPath.size()) {
            bestPath = new ArrayList<>(currentPath);
        }

        // Posibles direcciones de salto (arriba, abajo, izquierda, derecha)
        int[][] directions = {{-2, 0}, {2, 0}, {0, -2}, {0, 2}};

        for (int[] dir : directions) {
            int nextRow = row + dir[0];
            int nextCol = col + dir[1];
            int jumpOverRow = row + dir[0] / 2;
            int jumpOverCol = col + dir[1] / 2;

            // --- RESTRICCIONES (PODA) ---
            if (isValid(nextRow, nextCol) &&
                    board[jumpOverRow][jumpOverCol] == 'O' && // Debe haber una ficha para saltar
                    board[nextRow][nextCol] == 'X') {         // El destino debe estar vacío

                // --- PROBAR (Hacer el movimiento) ---
                char originalPiece = board[row][col];
                char originalJumped = board[jumpOverRow][jumpOverCol];

                board[row][col] = 'X';
                board[jumpOverRow][jumpOverCol] = 'X'; // La ficha saltada se "libera" (no se captura)
                board[nextRow][nextCol] = 'P';
                currentPath.add("Salto a (" + nextRow + ", " + nextCol + ")");

                // --- EXPLORAR (Llamada recursiva) ---
                // Intentar más saltos desde la nueva posición
                findLongestJumpPath(nextRow, nextCol, currentPath);

                // --- BACKTRACK (Deshacer el movimiento) ---
                // Revertir el estado del tablero y la ruta para probar otras opciones
                currentPath.remove(currentPath.size() - 1);
                board[row][col] = originalPiece;
                board[jumpOverRow][jumpOverCol] = originalJumped;
                board[nextRow][nextCol] = 'X';
            }
        }
        // Si no hay más saltos posibles desde esta posición, la función termina y retrocede.
    }

    private static boolean isValid(int row, int col) {
        return row >= 0 && row < boardSize && col >= 0 && col < boardSize;
    }
}