public class uc5 {

    // Method to validate move
    public static boolean isValidMove(char[][] board, int row, int col) {

        // Check boundaries
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            System.out.println("Invalid move! Position out of bounds.");
            return false;
        }

        // Check if cell is empty
        if (board[row][col] != '-') {
            System.out.println("Invalid move! Cell already occupied.");
            return false;
        }

        return true; // move is valid
    }

    public static void main(String[] args) {

        // Sample board initialization
        char[][] board = {
            {'-', '-', '-'},
            {'-', 'X', '-'},
            {'-', '-', '-'}
        };

        int row = 1;
        int col = 1;

        // Validate move
        if (isValidMove(board, row, col)) {
            System.out.println("Move is valid. You can proceed.");
        } else {
            System.out.println("Move rejected. Try again.");
        }
    }
}