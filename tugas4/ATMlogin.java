package tugas4;
import java.util.Scanner;

public class ATMlogin {
    public static void main(String[] args) {
        final String PIN_BENAR = "123456";
        final int MAKS_PERCAYAAN = 3;
        int percobaan = 0;

        Scanner scanner = new Scanner(System.in);

        while (percobaan < MAKS_PERCAYAAN) {
            System.out.print("Masukkan PIN (6 digit): ");
            String input = scanner.nextLine();

            
            if (input.length() != 6 || !input.matches("\\d{6}")) {
                System.out.println("Input tidak valid! PIN harus berupa 6 digit angka. Coba lagi.");
                continue; 
            }

            if (input.equals(PIN_BENAR)) {
                System.out.println("Selamat datang! Transaksi dapat dilanjutkan.");
                break; 
            } else {
                percobaan++;
                int sisa = MAKS_PERCAYAAN - percobaan;

                if (sisa > 0) {
                    System.out.println("PIN salah. Sisa percobaan: " + sisa);
                } else {
                    System.out.println("Kartu diblokir. Silakan hubungi bank.");
                }
            }
        }

        scanner.close();
    }
}

