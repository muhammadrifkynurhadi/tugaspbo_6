package tugas6_rifkynurhadi;

public class Soal2 {
    public static void main(String[] args) {
        String[] mobil = {"Tesla", "Suzuki", "Civic", "Mazda", "BMW"};

        for (int i = 0; i < mobil.length; i++) {
            if (mobil[i].equals("Suzuki")) {
                mobil[i] = "Honda"; 
                System.out.println("Nilai index yang diubah: " + i);
            }
        }
    }
}
