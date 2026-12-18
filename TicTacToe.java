import java.util.Scanner;

public class TicTacToe {
    private static final char EMPTY = ' ';
    private static final char[][] board = new char[3][3];

    private static void initializeBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = EMPTY;
            }
        }
    }

    private static void displayBoard() {
        System.out.println();
        for (int row = 0; row < 3; row++) {
            System.out.println(" " + board[row][0] + " | " + board[row][1] + " | " + board[row][2]);
            if (row < 2) System.out.println("---+---+---");
        }
        System.out.println();
    }

    private static boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3
            && col >= 0 && col < 3
            && board[row][col] == EMPTY;
    }

    private static boolean hasWon(char player) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) return true;
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player) return true;
        }

        return (board[0][0] == player && board[1][1] == player && board[2][2] == player)
            || (board[0][2] == player && board[1][1] == player && board[2][0] == player);
    }

    private static boolean isBoardFull() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (board[row][col] == EMPTY) return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean playAgain;

        System.out.println("=== TIC-TAC-TOE ===");
        do {
            initializeBoard();
            char currentPlayer = 'X';
            boolean gameOver = false;

            while (!gameOver) {
                displayBoard();
                System.out.println("Player " + currentPlayer + ", enter your move.");

                int row, col;
                while (true) {
                    System.out.print("Row (1-3): ");
                    while (!input.hasNextInt()) {
                        System.out.print("Please enter a number from 1 to 3: ");
                        input.next();
                    }
                    row = input.nextInt() - 1;

                    System.out.print("Column (1-3): ");
                    while (!input.hasNextInt()) {
                        System.out.print("Please enter a number from 1 to 3: ");
                        input.next();
                    }
                    col = input.nextInt() - 1;

                    if (isValidMove(row, col)) break;
                    System.out.println("That square is unavailable or outside the board. Try again.");
                }

                board[row][col] = currentPlayer;

                if (hasWon(currentPlayer)) {
                    displayBoard();
                    System.out.println("Player " + currentPlayer + " wins!");
                    gameOver = true;
                } else if (isBoardFull()) {
                    displayBoard();
                    System.out.println("It's a draw!");
                    gameOver = true;
                } else {
                    currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
                }
            }

            System.out.print("Play another round? (y/n): ");
            playAgain = input.next().equalsIgnoreCase("y");
        } while (playAgain);

        System.out.println("Thanks for playing!");
        input.close();
    }
}
