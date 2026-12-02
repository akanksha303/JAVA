package Recursion.Hard;
public class SudokuSolver {

    public static void solveSudoku(char[][] board) {
        solve(board);
    }

    private static boolean solve(char[][] board) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                // Find the next empty cell
                if (board[r][c] == '.') {
                    // Try digits '1' to '9'
                    for (char ch = '1'; ch <= '9'; ch++) {
                        if (isValid(board, r, c, ch)) {
                            board[r][c] = ch; // Place digit

                            if (solve(board)) {
                                return true; // Solved!
                            }

                            board[r][c] = '.'; // Backtrack
                        }
                    }
                    // No digit '1'-'9' worked -> trigger backtracking
                    return false;
                }
            }
        }
        // All cells are filled
        return true;
    }

    private static boolean isValid(char[][] board, int row, int col, char ch) {
        int boxRowStart = 3 * (row / 3);
        int boxColStart = 3 * (col / 3);

        for (int i = 0; i < 9; i++) {
            if (board[row][i] == ch) return false; // Check row
            if (board[i][col] == ch) return false; // Check column
            if (board[boxRowStart + i / 3][boxColStart + i % 3] == ch) return false; // Check 3x3 box
        }
        return true;
    }

    private static void printBoard(char[][] board) {
        for (int r = 0; r < 9; r++) {
            if (r % 3 == 0 && r != 0) {
                System.out.println("------+-------+------");
            }
            for (int c = 0; c < 9; c++) {
                if (c % 3 == 0 && c != 0) {
                    System.out.print("| ");
                }
                System.out.print(board[r][c] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        char[][] board = {
            {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
            {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
            {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
            {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
            {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
            {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
            {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
            {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
            {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };

        System.out.println("Before Solving:");
        printBoard(board);

        solveSudoku(board);

        System.out.println("\nAfter Solving:");
        printBoard(board);
    }
}
