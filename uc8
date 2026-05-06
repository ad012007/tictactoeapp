import java.util.Random;
import java.util.Scanner;

public class uc8 {

    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();

    // Print board
    public static void printBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Convert slot to index
    public static int[] convertSlotToIndex(int slot) {
        return new int[]{(slot - 1) / 3, (slot - 1) % 3};
    }

    // Validate move
    public static boolean isValidMove(char[][] board, int row, int col) {
        return (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == '-');
    }

    // Place move
    public static void placeMove(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // Check win
    public static boolean checkWin(char[][] b, char s) {

        // Rows & Columns
        for (int i = 0; i < 3; i++) {
            if ((b[i][0] == s && b[i][1] == s && b[i][2] == s) ||
                (b[0][i] == s && b[1][i] == s && b[2][i] == s)) {
                return true;
            }
        }

        // Diagonals
        if ((b[0][0] == s && b[1][1] == s && b[2][2] == s) ||
            (b[0][2] == s && b[1][1] == s && b[2][0] == s)) {
            return true;
        }

        return false;
    }

    // Check draw
    public static boolean isBoardFull(char[][] board) {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == '-')
                    return false;
        return true;
    }

    // Player move
    public static void playerMove(char[][] board, char symbol) {
        int slot;
        while (true) {
            System.out.print("Enter slot (1-9): ");
            if (sc.hasNextInt()) {
                slot = sc.nextInt();
                int[] idx = convertSlotToIndex(slot);
                if (isValidMove(board, idx[0], idx[1])) {
                    placeMove(board, idx[0], idx[1], symbol);
                    break;
                } else {
                    System.out.println("Invalid move!");
                }
            } else {
                System.out.println("Enter a number!");
                sc.next();
            }
        }
    }

    // Computer move
    public static void computerMove(char[][] board, char symbol) {
        while (true) {
            int slot = rand.nextInt(9) + 1;
            int[] idx = convertSlotToIndex(slot);
            if (isValidMove(board, idx[0], idx[1])) {
                placeMove(board, idx[0], idx[1], symbol);
                System.out.println("Computer chose: " + slot);
                break;
            }
        }
    }

    public static void main(String[] args) {

        char[][] board = {
            {'-', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
        };

        char playerSymbol = 'X';
        char computerSymbol = 'O';
        boolean playerTurn = true;
        boolean gameOver = false;

        System.out.println("=== Tic-Tac-Toe ===");

        while (!gameOver) {

            printBoard(board);

            if (playerTurn) {
                System.out.println("Your Turn");
                playerMove(board, playerSymbol);

                if (checkWin(board, playerSymbol)) {
                    printBoard(board);
                    System.out.println("You Win!");
                    gameOver = true;
                }

            } else {
                System.out.println("Computer Turn");
                computerMove(board, computerSymbol);

                if (checkWin(board, computerSymbol)) {
                    printBoard(board);
                    System.out.println("Computer Wins!");
                    gameOver = true;
                }
            }

            // Check draw
            if (!gameOver && isBoardFull(board)) {
                printBoard(board);
                System.out.println("It's a Draw!");
                gameOver = true;
            }

            // Switch turn
            playerTurn = !playerTurn;
        }
    }
}