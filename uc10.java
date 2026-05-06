public class uc10 {

    // Method to check if board is full
    public static boolean isBoardFull(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-') {
                    return false; // empty cell found
                }
            }
        }
        return true; // no empty cells
    }

    // Optional: reuse win check (for proper draw logic)
    public static boolean checkWin(char[][] board, char symbol) {

        // Rows & Columns
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) ||
                (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol)) {
                return true;
            }
        }

        // Diagonals
        if ((board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) ||
            (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol)) {
            return true;
        }

        return false;
    }

    // Method to detect draw
    public static boolean isDraw(char[][] board) {
        // Draw = board full AND no winner
        return isBoardFull(board) &&
               !checkWin(board, 'X') &&
               !checkWin(board, 'O');
    }

    public static void main(String[] args) {

        // Sample draw board
        char[][] board = {
            {'X', 'O', 'X'},
            {'X', 'O', 'O'},
            {'O', 'X', 'X'}
        };

        if (isDraw(board)) {
            System.out.println("It's a Draw!");
        } else {
            System.out.println("Game not a draw yet.");
        }
    }
}