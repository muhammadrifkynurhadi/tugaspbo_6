package tugas6_rifkynurhadi;

public class Soal1 {
    public static void main(String[] args) {

        // Variasi 1: Mendefinisikan array dengan ukuran tertentu
        int[] array1 = new int[5];
        array1[0] = 10;
        array1[1] = 20;
        array1[2] = 30;
        array1[3] = 40;
        array1[4] = 50;

        // Variasi 2: Mendefinisikan array langsung dengan isinya
        int[] array2 = { 5, 10, 15, 20, 25 };

        // Variasi 3: Mendefinisikan array menggunakan sintaks alternatif
        int array3[] = new int[]{ 100, 200, 300, 400 };

        // Cetak semua array
        System.out.println("Isi array1:");
        for (int i : array1) {
            System.out.print(i + " ");
        }

        System.out.println("\n\nIsi array2:");
        for (int i : array2) {
            System.out.print(i + " ");
        }

        System.out.println("\n\nIsi array3:");
        for (int i : array3) {
            System.out.print(i + " ");
        }

        System.out.println();
    }
}