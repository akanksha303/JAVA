package Recursion.Hard;
import java.util.*;

public class NQueens {
    public static List<List<String>> solveNQueens(int n) {
        List<List<String>> solutions = new ArrayList<>();
        char[][] board = new char[n][n];
        for (char[] row : board) Arrays.fill(row, '.');
        
        solve(0, n, board, solutions);
        return solutions;
    }

    private static void solve(int row, int n, char[][] board, List<List<String>> solutions) {
        if (row == n) {
            List<String> current = new ArrayList<>();
            for (char[] r : board) current.add(new String(r));
            solutions.add(current);
            return;
        }

        for (int col = 0; col < n; col++) {
            if (isSafe(board, row, col, n)) {
                board[row][col] = 'Q';
                solve(row + 1, n, board, solutions);
                board[row][col] = '.'; // Backtrack
            }
        }
    }

    private static boolean isSafe(char[][] board, int row, int col, int n) {
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') return false;
        }
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') return false;
        }
        for (int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++) {
            if (board[i][j] == 'Q') return false;
        }
        return true;
    }

    public static void main(String[] args) {
        int n = 4;
        List<List<String>> res = solveNQueens(n);
        System.out.println("Total solutions: " + res.size());
        for (List<String> sol : res) {
            for (String r : sol) System.out.println(r);
            System.out.println();
        }
    }
}

