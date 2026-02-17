import java.util.Scanner;

public class Projek2 {
    public static double kiraDiskaun(double harga, boolean member) {
        double diskaun = 0, diskaunPrice;

        if (harga >= 100) {
            diskaun += 10;
            if (member == true) {
                diskaun += 5;
            } else {
                diskaun += 0;
            }
        } else {
            diskaun += 0;
            if (member == true) {
                diskaun += 5;
            } else {
                diskaun += 0;
            }
        }

        diskaunPrice = harga * (diskaun / 100);

        return diskaunPrice;
    }

    public static boolean statusMember(String member) {
        if (member.equalsIgnoreCase("Y")) {
            return true;
        } else {
            return false;
        }
    }

    public static void receipt(double price, double diskaunPrice) {
        double finalPrice = price - diskaunPrice;
        System.out.print("\n\n---- RESIT ----");
        System.out.print("\nHarga asal: RM" + price);
        System.out.print("\nDiskaun: RM" + diskaunPrice);
        System.out.print("\nJumlah bayar: RM" + finalPrice + "\n");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double price, diskaunPrice;
        String status, system;

        do {
            System.out.print("=== SISTEM KIRA DISKAUN ===");

            System.out.print("\n\nMasukkan harga barang (RM): ");
            price = input.nextDouble();
            input.nextLine();

            System.out.print("Adakah anda member? (Y/N): ");
            status = input.nextLine();

            boolean newStatus = statusMember(status);
            diskaunPrice = kiraDiskaun(price, newStatus);

            receipt(price, diskaunPrice);

            System.out.print("\nNak kira lagi? (Y/N): ");
            system = input.nextLine();

        } while (system.equalsIgnoreCase("Y"));

        System.out.print("\nTerima Kasih!");
    }
}
