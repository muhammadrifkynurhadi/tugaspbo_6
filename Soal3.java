package tugas6_rifkynurhadi;

import java.util.Arrays;
import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan elemen ke-" + i + ": ");
            arr[i] = sc.nextInt();
        }

        int max = arr[0], min = arr[0];
        int idxMax = 0, idxMin = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] > max) { max = arr[i]; idxMax = i; }
            if (arr[i] < min) { min = arr[i]; idxMin = i; }
        }

        System.out.println("Nilai terbesar: " + max + " (index " + idxMax + ")");
        System.out.println("Nilai terkecil: " + min + " (index " + idxMin + ")");

        int total = 0;
        for (int i : arr) total += i;
        double rata = (double) total / n;

        System.out.println("Jumlah seluruh data: " + total);
        System.out.println("Rata-rata: " + rata);

        int jGanjil = 0;
        for (int i = 1; i < arr.length; i += 2) jGanjil += arr[i];

        int jGenap = 0;
        for (int i = 0; i < arr.length; i += 2) jGenap += arr[i];

        System.out.println("Jumlah index ganjil: " + jGanjil);
        System.out.println("Jumlah index genap: " + jGenap);

        // g. cek ganjil/genap
        if (jGanjil % 2 == 0) System.out.println("Jumlah index ganjil adalah GENAP");
        else System.out.println("Jumlah index ganjil adalah GANJIL");

        // h. sorting
        Arrays.sort(arr);
        System.out.println("Array setelah diurutkan: " + Arrays.toString(arr));
    }
}