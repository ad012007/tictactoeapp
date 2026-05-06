import java.util.Scanner;

public class uc3 {

    // Method to get user slot input
    public static int getUserSlot() {
        Scanner sc = new Scanner(System.in);
        int slot;

        while (true) {
            System.out.print("Enter a slot number (1-9): ");

            // Check if input is an integer
            if (sc.hasNextInt()) {
                slot = sc.nextInt();

                // Validate range
                if (slot >= 1 && slot <= 9) {
                    return slot; // valid input
                } else {
                    System.out.println("Invalid input! Please enter a number between 1 and 9.");
                }
            } else {
                System.out.println("Invalid input! Please enter a valid number.");
                sc.next(); // clear invalid input
            }
        }
    }

    public static void main(String[] args) {

        // Call method
        int userSlot = getUserSlot();

        // Display chosen slot
        System.out.println("You selected slot: " + userSlot);
    }
}