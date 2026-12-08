import java.util.Scanner;

public class TicTacToe {

    static char[][] board = new char[3][3];
    static char currentPlayer = 'X';

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean playAgain = true;

        while (playAgain) {

            initializeBoard();

            boolean gameOver = false;
            int moves = 0;

            System.out.println("TIC TAC TOE GAME ");

            while (!gameOver) {

                displayBoard();

                System.out.println("Player " + currentPlayer + "'s turn");

                System.out.print("Enter row (1-3): ");
                int row = sc.nextInt() - 1;

                System.out.print("Enter column (1-3): ");
                int col = sc.nextInt() - 1;

                // Validate position
                if (row < 0 || row >= 3 ||
                    col < 0 || col >= 3) {

                    System.out.println("Invalid position!");
                    continue;
                }

                // Check occupied position
                if (board[row][col] != ' ') {

                    System.out.println("Position already occupied!");
                    continue;
                }

                board[row][col] = currentPlayer;
                moves++;

                // Check winner
                if (checkWinner()) {

                    displayBoard();

                    System.out.println(
                        "Player " + currentPlayer + " Wins!"
                    );

                    gameOver = true;
                }

                // Check draw
                else if (moves == 9) {

                    displayBoard();

                    System.out.println("Game Draw!");

                    gameOver = true;
                }

                // Switch player
                else {

                    if (currentPlayer == 'X') {
                        currentPlayer = 'O';
                    } else {
                        currentPlayer = 'X';
                    }
                }
            }

            System.out.print("Play again? (1 = Yes, 0 = No): ");
            int choice = sc.nextInt();

            if (choice != 1) {
                playAgain = false;
            }
        }

        System.out.println("Thank you for playing!");

        sc.close();
    }

    // Initialize board
    static void initializeBoard() {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                board[i][j] = ' ';
            }
        }

        currentPlayer = 'X';
    }

    // Display board
    static void displayBoard() {

        System.out.println();

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print(" " + board[i][j] + " ");

                if (j < 2) {
                    System.out.print("|");
                }
            }

            System.out.println();

            if (i < 2) {
                System.out.println("---+---+---");
            }
        }

        System.out.println();
    }

    // Check winning condition
    static boolean checkWinner() {

        // Check rows
        for (int i = 0; i < 3; i++) {

            if (board[i][0] == currentPlayer &&
                board[i][1] == currentPlayer &&
                board[i][2] == currentPlayer) {

                return true;
            }
        }

        // Check columns
        for (int j = 0; j < 3; j++) {

            if (board[0][j] == currentPlayer &&
                board[1][j] == currentPlayer &&
                board[2][j] == currentPlayer) {

                return true;
            }
        }

        // Check diagonals
        if (board[0][0] == currentPlayer &&
            board[1][1] == currentPlayer &&
            board[2][2] == currentPlayer) {

            return true;
        }

        if (board[0][2] == currentPlayer &&
            board[1][1] == currentPlayer &&
            board[2][0] == currentPlayer) {

            return true;
        }

        return false;
    }
}