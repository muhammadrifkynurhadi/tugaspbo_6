package tugas6_rifkynurhadi;

import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah baris: ");
        int baris = sc.nextInt();

        System.out.print("Jumlah kolom: ");
        int kolom = sc.nextInt();

        int[][] A = new int[baris][kolom];
        int[][] B = new int[baris][kolom];
        int[][] C = new int[baris][kolom];

        System.out.println("Input matriks A:");
        for (int i = 0; i < baris; i++)
            for (int j = 0; j < kolom; j++)
                A[i][j] = sc.nextInt();

        System.out.println("Input matriks B:");
        for (int i = 0; i < baris; i++)
            for (int j = 0; j < kolom; j++)
                B[i][j] = sc.nextInt();

        // penjumlahan
        for (int i = 0; i < baris; i++)
            for (int j = 0; j < kolom; j++)
                C[i][j] = A[i][j] + B[i][j];

        System.out.println("Hasil penjumlahan:");
        for (int[] x : C) {
            for (int y : x) System.out.print(y + " ");
            System.out.println();
        }
    }
}