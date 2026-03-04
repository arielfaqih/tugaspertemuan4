//Buatlah algoritma dalam bahasa Java, menampilkan bilangan dari satu sampai dengan n, dimana n diinput dari alat masukan, n>=1
import java.util.Scanner;

public class TUGAS3_NIMGANJIL_NO1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nilai n (n>=1): ");
        int n = input.nextInt();

        if (n >= 1) {
            System.out.println("Bilangan dari 1 sampai " + n + ":");
            for (int i = 1; i <= n; i++) {
                System.out.print(i + " ");
            }
        } else {
            System.out.println("Input tidak valid. n harus lebih besar atau sama dengan 1.");
        }

        input.close();
    }
}