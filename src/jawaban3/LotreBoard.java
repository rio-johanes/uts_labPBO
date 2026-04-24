package jawaban3;

import java.util.Random;

public class LotreBoard {
    private char[][] board; 
    private boolean[][] revealed; 
    private int[][] data; 
    private int safeCount; 

    public LotreBoard() {
        board = new char[4][5];
        revealed = new boolean[4][5];
        data = new int[4][5];
        safeCount = 0;
        
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                board[i][j] = '*';
                revealed[i][j] = false;
                data[i][j] = 0; 
            }
        }
    }

    public void generateBoard() {
        Random rand = new Random();
        int bombsPlaced = 0;

        while (bombsPlaced < 2) {
            int r = rand.nextInt(4);
            int c = rand.nextInt(5);

            if (data[r][c] == 0) { 
                data[r][c] = 1;
                bombsPlaced++;
            }
        }
    }

    public void displayBoard() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public boolean guess(int row, int col) {
        if (row < 0 || row >= 4 || col < 0 || col >= 5) {
            System.out.println("Input di luar batas papan!");
            return true; 
        }

        if (revealed[row][col]) {
            System.out.println("Kotak telah dibuka sebelumnya!");
            return true; 
        }

        revealed[row][col] = true;

        if (data[row][col] == 1) { 
            board[row][col] = 'X';
            return false;
        } else { 
            board[row][col] = 'O'; 
            safeCount++;
            System.out.println("Kotak Aman");
            return true;
        }
    }

    public boolean isGameOver() {
        return safeCount == 18;
    }
    
    public void revealAll() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                 if (data[i][j] == 1) {
                     board[i][j] = 'X';
                 } else {
                     board[i][j] = 'O';
                 }
            }
        }
    }
}