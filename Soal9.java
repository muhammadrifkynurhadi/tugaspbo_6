package tugas6_rifkynurhadi;

public class Soal9 {
    public static void main(String[] args) {
        int[] age = {12, 4, 5, 2, 6};

        // Cara 1: for biasa
        for (int i = 0; i < age.length; i++)
            System.out.println("Index " + i + ": " + age[i]);

        // Cara 2: for-each
        for (int a : age)
            System.out.println(a);
    }
}