package tugas6_rifkynurhadi;

    class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("Thread berjalan: " + Thread.currentThread().getName());
    }
}

public class Soal7 {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();
    }
}