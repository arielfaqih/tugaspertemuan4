//Buatlah algoritma dalam bahasa Java, menampilkan banyaknya bilangan ganjil dari batasAwal dan batasAkhir yang diinput dari alat masukan. 
import java.util.Scanner;

public class TUGAS3_NIMGANJIL_NO2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan batas awal: ");
        int batasAwal = input.nextInt();
        System.out.print("Masukkan batas akhir: ");
        int batasAkhir = input.nextInt();

        if (batasAwal <= batasAkhir) {
            int countGanjil = 0;
            for (int i = batasAwal; i <= batasAkhir; i++) {
                if (i % 2 != 0) {
                    countGanjil++;
                }
            }
            System.out.println("Banyaknya bilangan ganjil antara " + batasAwal + " dan " + batasAkhir + ": " + countGanjil);
        } else {
            System.out.println("Input tidak valid. Batas awal harus kurang dari atau sama dengan batas akhir.");
        }

        input.close();
    }
}