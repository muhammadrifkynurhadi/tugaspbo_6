package tugas6_rifkynurhadi;

import java.util.Scanner;

class Worker extends Thread {
    public void run() {
        System.out.println("Thread: " + getName() + " berjalan");
    }
}

public class Soal8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Jumlah thread yang ingin dibuat: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            new Worker().start();
        }
    }
}