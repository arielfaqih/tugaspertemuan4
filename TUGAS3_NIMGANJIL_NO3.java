// Buatlah algoritma dalam bahasa Java, menghitung n!, dimana n>=0, 0!=1, dengan tampilan sebagai berikut, jika diinput n=5, maka keluarannya harus 5!=5*4*3*2*1=120:
import java.util.Scanner;

public class TUGAS3_NIMGANJIL_NO3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nilai n (n>=0): ");
        int n = input.nextInt();

        if (n >= 0) {
            long factorial = 1;
            StringBuilder output = new StringBuilder(n + "!=");
            for (int i = n; i > 0; i--) {
                factorial *= i;
                output.append(i);
                if (i > 1) {
                    output.append("*");
                }
            }
            output.append("=").append(factorial);
            System.out.println(output.toString());
        } else {
            System.out.println("Input tidak valid. n harus lebih besar atau sama dengan 0.");
        }

        input.close();
    }
}