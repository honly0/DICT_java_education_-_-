package TicTacToe;

import java.util.Scanner;

public class TicTacToe {

    
    private static void printBoard(char[][] board) {
        System.out.println("---------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println("|");
        }
        System.out.println("---------");
    }

    
    private static boolean hasWinner(char[][] board, char player) {
        
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player &&
                board[i][1] == player &&
                board[i][2] == player) {
                return true;
            }
        }
        
        for (int j = 0; j < 3; j++) {
            if (board[0][j] == player &&
                board[1][j] == player &&
                board[2][j] == player) {
                return true;
            }
        }
        
        if (board[0][0] == player &&
            board[1][1] == player &&
            board[2][2] == player) {
            return true;
        }

        if (board[0][2] == player &&
            board[1][1] == player &&
            board[2][0] == player) {
            return true;
        }

        return false;
    }

    
    private static boolean isBoardFull(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        char[][] board = new char[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' '; 
            }
        }

        
        printBoard(board);

        char currentPlayer = 'X'; 

        
        while (true) {
            System.out.print("Enter the coordinates: ");
            String line = scanner.nextLine();

            int row;
            int col;

        
            String[] parts = line.trim().split("\\s+");
            if (parts.length != 2) {
                System.out.println("You should enter numbers!");
                continue;
            }

            try {
                row = Integer.parseInt(parts[0]);
                col = Integer.parseInt(parts[1]);
            } catch (NumberFormatException e) {
                System.out.println("You should enter numbers!");
                continue;
            }

            
            if (row < 1 || row > 3 || col < 1 || col > 3) {
                System.out.println("Coordinates should be from 1 to 3!");
                continue;
            }

            
            int i = row - 1;     
            int j = col - 1;    

            
            if (board[i][j] != ' ') {
                System.out.println("This cell is occupied! Choose another one!");
                continue;
            }

            
            board[i][j] = currentPlayer;

            
            printBoard(board);

            
            if (hasWinner(board, currentPlayer)) {
                System.out.println(currentPlayer + " wins");
                break;
            } else if (isBoardFull(board)) {
                System.out.println("Draw");
                break;
            }

            
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        scanner.close();
    }
}
