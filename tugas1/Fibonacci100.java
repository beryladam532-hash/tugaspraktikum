package tugas1;
public class Fibonacci100 {
    public static void main(String[] args) {
        int a = 0, b = 1;
       
        System.out.print(a);

        while (b <= 100) {
            
            System.out.print(", " + b);
            int c = a + b;
            a = b;
            b = c;
        }
    }
}
