package tugas1;
import java.util.Scanner;

public class FibonacciRange {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan batas bawah: ");
        int min = scanner.nextInt();

        System.out.print("Masukkan batas atas: ");
        int max = scanner.nextInt();

        int a = 0, b = 1;

        while (a <= max) {
            if (a >= min) {
                System.out.print(a + " ");
            }
            int c = a + b;
            a = b;
            b = c;
        }

        scanner.close();
    }
}