package tugas2;
import java.util.Scanner;

public class MenuInteraktif {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int pilihan;

        do {
            // Tampilkan menu
            System.out.println("=== MENU ===");
            System.out.println("1. Cetak bilangan genap dari 1 sampai N");
            System.out.println("2. Hitung jumlah angka dari 1 sampai N");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu (1-3): ");
            pilihan = scanner.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan nilai N: ");
                    int n1 = scanner.nextInt();
                    System.out.print("Bilangan genap dari 1 sampai " + n1 + ": ");
                    for (int i = 2; i <= n1; i += 2) {
                        System.out.print(i + " ");
                    }
                    System.out.println();
                    break;

                case 2:
                    System.out.print("Masukkan nilai N: ");
                    int n2 = scanner.nextInt();
                    int jumlah = 0;
                    for (int i = 1; i <= n2; i++) {
                        jumlah += i;
                    }
                    System.out.println("Jumlah angka dari 1 sampai " + n2 + " adalah " + jumlah);
                    break;

                case 3:
                    System.out.println("Program selesai. Terima kasih!");
                    break;

                default:
                    System.out.println("Input tidak valid! Silakan pilih antara 1, 2, atau 3.");
                    break;
            }
        } while (pilihan != 3);

        scanner.close();
    }
}
