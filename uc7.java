import java.util.Random;

public class uc7 {

    // Convert slot (1–9) to row & column
    public static int[] convertSlotToIndex(int slot) {
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;
        return new int[]{row, col};
    }

    // Validate move
    public static boolean isValidMove(char[][] board, int row, int col) {
        return (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == '-');
    }

    // Place move
    public static void placeMove(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // Print board
    public static void printBoard(char[][] board) {
        System.out.println("Board:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Computer move logic
    public static void computerMove(char[][] board, char symbol) {
        Random rand = new Random();
        int slot, row, col;

        while (true) {
            // Step 1: Generate random slot (1–9)
            slot = rand.nextInt(9) + 1;

            // Step 2: Convert to indices
            int[] index = convertSlotToIndex(slot);
            row = index[0];
            col = index[1];

            // Step 3: Validate
            if (isValidMove(board, row, col)) {
                // Step 4: Place move
                placeMove(board, row, col, symbol);
                System.out.println("Computer chose slot: " + slot);
                break;
            }
            // else retry
        }
    }

    public static void main(String[] args) {

        // Sample board
        char[][] board = {
            {'X', 'O', 'X'},
            {'-', 'O', '-'},
            {'-', '-', 'X'}
        };

        printBoard(board);

        // Computer plays 'O'
        computerMove(board, 'O');

        printBoard(board);
    }
}