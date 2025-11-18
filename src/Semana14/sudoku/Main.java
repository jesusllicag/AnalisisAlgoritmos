package Semana14.sudoku;

public class Main {
    public static void main(String[] args) {
        Menu menu = new Menu();
        String difficulty = menu.chooseDifficulty();

        FileLoader loader = new FileLoader();
        int[][] sudoku = loader.loadSudoku(difficulty);

        SudokuInterfaz sudokuUI = new SudokuInterfaz(sudoku);
        sudokuUI.startGame();
    }
}
