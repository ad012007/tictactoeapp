public class uc4 {

    // Utility method to convert slot to row & column
    public static int[] convertSlotToIndex(int slot) {
        int row = (slot - 1) / 3;   // integer division
        int col = (slot - 1) % 3;   // modulo
        return new int[]{row, col};
    }

    public static void main(String[] args) {

        int slot = 5; // Example input (can be taken from UC3)

        int[] index = convertSlotToIndex(slot);

        System.out.println("Slot: " + slot);
        System.out.println("Row: " + index[0]);
        System.out.println("Column: " + index[1]);
    }
}