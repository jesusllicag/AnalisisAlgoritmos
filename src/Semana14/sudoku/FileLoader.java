package Semana14.sudoku;

import java.io.*;

public class FileLoader {

    public int[][] loadSudoku(String difficulty) {
        String path = "src/Semana14/sudoku/assets/" + difficulty + ".txt";
        int[][] board = new int[9][9];

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            int row = 0;
            while ((line = br.readLine()) != null && row < 9) {
                String[] values = line.split(" ");
                for (int col = 0; col < 9; col++) {
                    board[row][col] = Integer.parseInt(values[col]);
                }
                row++;
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }

        return board;
    }
}
