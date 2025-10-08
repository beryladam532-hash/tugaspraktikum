package tugas3;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Klinik {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Queue<Integer> antrian = new LinkedList<>();
        final int MAKS_ANTRIAN = 10;

        
        System.out.print("Masukkan jumlah pasien yang datang: ");
        int jumlahPasien = scanner.nextInt();

       
        for (int nomorPasien = 1; nomorPasien <= jumlahPasien; nomorPasien++) {
          
            if (antrian.size() == MAKS_ANTRIAN) {
                int pasienDilayani = antrian.poll(); 
                System.out.println("Antrian penuh. Pasien nomor " + pasienDilayani + " telah dilayani.");
            }

           
            antrian.add(nomorPasien);
            System.out.println("Pasien nomor " + nomorPasien + " masuk antrian.");
        }

        
        System.out.println("\nPasien yang masih dalam antrian:");
        for (int pasien : antrian) {
            System.out.println("Pasien nomor " + pasien);
        }

        scanner.close();
    }
}
