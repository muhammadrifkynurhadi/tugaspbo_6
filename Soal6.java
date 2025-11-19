package tugas6_rifkynurhadi;

import java.util.Scanner;

public class Soal6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Masukkan jumlah bilangan: ");
            int n = sc.nextInt();

            int[] arr = new int[n];
            int total = 0;

            for (int i = 0; i < n; i++) {
                System.out.print("Bilangan ke-" + (i + 1) + ": ");
                arr[i] = sc.nextInt();
                total += arr[i];
            }

            System.out.println("Rata-rata = " + (double) total / n);
        } catch (Exception e) {
            System.out.println("Input harus berupa angka!");
        }
    }
}