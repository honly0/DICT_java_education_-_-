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

    // Проверка, есть ли победитель
    private static boolean hasWinner(char[][] board, char player) {
        // строки
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player &&
                board[i][1] == player &&
                board[i][2] == player) {
                return true;
            }
        }
        // столбцы
        for (int j = 0; j < 3; j++) {
            if (board[0][j] == player &&
                board[1][j] == player &&
                board[2][j] == player) {
                return true;
            }
        }
        // диагонали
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

    // Проверка, есть ли пустые клетки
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

    // Этап 5: финальная логика игры от начала и до конца
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // создаём пустое поле 3x3 (Этап 1)
        char[][] board = new char[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' '; // пустая клетка
            }
        }

        // печатаем пустое поле (Этап 5 начало)
        printBoard(board);

        char currentPlayer = 'X'; // первым ходит X по условию

        // игровой цикл - Этап 5
        while (true) {
            System.out.print("Enter the coordinates: ");
            String line = scanner.nextLine();

            int row;
            int col;

            // Проверка: введены ли числа (Этап 4)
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

            // Проверка диапазона координат (Этап 4)
            if (row < 1 || row > 3 || col < 1 || col > 3) {
                System.out.println("Coordinates should be from 1 to 3!");
                continue;
            }

            // Преобразуем координаты пользователя (1..3) в индексы массива (0..2)
            int i = row - 1;     // по вертикали (сверху вниз)
            int j = col - 1;     // по горизонтали (слева направо)

            // Проверка, занята ли клетка (Этап 4)
            if (board[i][j] != ' ') {
                System.out.println("This cell is occupied! Choose another one!");
                continue;
            }

            // Делаем ход текущего игрока
            board[i][j] = currentPlayer;

            // Печатаем поле после хода (Этап 5)
            printBoard(board);

            // Проверяем результат (Этап 3 + Этап 5)
            if (hasWinner(board, currentPlayer)) {
                System.out.println(currentPlayer + " wins");
                break;
            } else if (isBoardFull(board)) {
                System.out.println("Draw");
                break;
            }

            // Меняем игрока X ↔ O (Этап 5)
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        scanner.close();
    }
}
