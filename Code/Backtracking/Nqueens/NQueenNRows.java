package Nqueens;

import javax.swing.*;

public class NQueenNRows {
    static int count =0;
    public static boolean isSafe(char board[][],int row,int col){
        //vertical up
        for (int i =row -1; i >=0 ; i--) {
            if (board[i][col] == 'Q'){
                return false;
            }
        }
        //left diagonal
        for (int i =row -1,j=col-1; i >=0 &&j>=0 ; i--,j--) {
            if (board[i][j] == 'Q'){
                return false;
            }
        }
        //right diagonal
        for (int i =row -1,j=col+1; i >=0 &&j<board.length ; i--,j++) {
            if (board[i][j] == 'Q'){
                return false;
            }
        }
        return true;
    }
    public static void nQueens(char board[][],int row){
        //base case
        if(row == board.length){
//            printBoard(board);
            count++;
            return;
        }
        //column loop
        for (int i = 0; i < board.length; i++) {
            if (isSafe(board,row,i)){
                board[row][i] = 'Q';
                nQueens(board,row+1);
                board[row][i] = 'x';//backtracking step
            }

        }
    }

    public static void printBoard(char board[][]){
        System.out.println("----------chess board-----------");
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int  n =4;
        char board[][] = new char[n][n];

        for(int i=0;i<n;i++){
            for (int j = 0; j < n; j++) {
                board[i][j] = 'x';
            }
        }
        nQueens(board,0);

        System.out.println("Total no. of ways we place n queen in rows : "+count);
    }



}
