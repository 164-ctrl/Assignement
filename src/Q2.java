public class Q2 {

    public static void main(String[] args) {

        // Pakistani currency denominations (largest to smallest)
        int[] denominations = {5000, 1000, 500, 100, 50, 20, 10, 5, 2, 1};

        int amount = 1988;
        int remaining = amount;

        System.out.println(" ");
        System.out.println("  Coin Change Problem (PKR)  ");
        System.out.println(" ");
        System.out.println("  Total Amount: Rs. " + amount);
        System.out.println("------------------------------");

        int totalPieces = 0;

        for (int denom : denominations) {
            if (remaining >= denom) {
                int count = remaining / denom;
                remaining -= count * denom;

                String type = (denom >= 10) ? "Note" : "Coin";
                System.out.printf("  Rs. %-5d %-5s x %d = Rs. %d%n",
                        denom, type, count, denom * count);

                totalPieces += count;
            }
            if (remaining == 0) break;
        }

        System.out.println("------------------------------");
        System.out.println();
        System.out.println("  Total Notes/Coins: " + totalPieces);
        System.out.println();
    }
}
