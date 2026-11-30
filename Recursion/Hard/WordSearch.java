package Recursion.Hard;

import java.util.*;

public class WordSearch {

    private static boolean exists(char[][] board, String word){
        for(int r=0; r<board.length; r++){
            for(int c=0; c<board[0].length; c++){
                if(dfs(board, word , r, c,0)){
                    return  true;
                }
            }
        }
        return false;
    }
    //Back
    private static boolean dfs(char[][] board , String word, int r, int c, int index){

        if(r<0 || r>=board.length || c<0 || c>board[0].length || board[r][c]!=word.charAt(index)){
            return  false;
        }

        if(index==word.length()-1){
            return true;
        }

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        char temp = board[r][c];
        board[r][c] = '#'; // Mark visited


        for (int i = 0; i < 4; i++) {
            if (dfs(board, word, r + dr[i], c + dc[i], index + 1)) {
                return true;
            }
        }

        board[r][c] = temp; // Backtrack
        return false;
    }
    

    public static void main(String[] args) {
        char[][] board = {
            {'A', 'B', 'C', 'E'},
            {'S', 'F', 'C', 'S'},
            {'A', 'D', 'E', 'E'}
        };

        String word = "ABCCED";

        if (exists(board, word)) {
            System.out.println("Word \"" + word + "\" found!");
        } else {
            System.out.println("Word \"" + word + "\" NOT found.");
        }
    }
    
}
