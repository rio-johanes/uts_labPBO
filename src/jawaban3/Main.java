package jawaban3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LotreBoard gameBoard = new LotreBoard();
        
        System.out.println("Welcome to E-Lottery Gosok");
        gameBoard.generateBoard();
        gameBoard.displayBoard();

        boolean isAlive = true;

        while (isAlive && !gameBoard.isGameOver()) {
            System.out.print("\nMasukkan tebakan anda (baris dan kolom): ");
            int row = scanner.nextInt();
            int col = scanner.nextInt();

            isAlive = gameBoard.guess(row, col);
            
            if (isAlive && !gameBoard.isGameOver()) {
                 gameBoard.displayBoard();
            }
        }

        System.out.println();
        if (!isAlive) {
            System.out.println("BOOM! Anda menemukan bom! Permainan berakhir.");
            gameBoard.revealAll(); 
            gameBoard.displayBoard();
        } else {
            System.out.println("Selamat anda menang!");
            gameBoard.displayBoard();
        }
        
        System.out.println("\n#SemangatIKLC\n#SemangatMengajar");
        scanner.close();
    }
}