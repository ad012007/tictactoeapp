import java.util.Random;

public class uc2 {

    public static void main(String[] args) {

        // Step 1: Create Random object
        Random rand = new Random();

        // Step 2: Toss (0 or 1)
        int toss = rand.nextInt(2);

        // Step 3: Game state variables
        char player1Symbol;
        char player2Symbol;
        String currentPlayer;

        // Step 4: Assign symbols and decide who starts
        if (toss == 0) {
            player1Symbol = 'X';
            player2Symbol = 'O';
            currentPlayer = "Player 1";
        } else {
            player1Symbol = 'O';
            player2Symbol = 'X';
            currentPlayer = "Player 2";
        }

        // Step 5: Display results
        System.out.println("=== Toss Result ===");

        if (toss == 0) {
            System.out.println("Player 1 won the toss!");
        } else {
            System.out.println("Player 2 won the toss!");
        }

        System.out.println("Player 1 symbol: " + player1Symbol);
        System.out.println("Player 2 symbol: " + player2Symbol);
        System.out.println(currentPlayer + " will start first.");
    }
}