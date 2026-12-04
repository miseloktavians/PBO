package Pertemuan_10.Quiz;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String hasilKatalog = ""; // Penampung sementara agar output dicetak rapi di akhir

        System.out.println("====================================================");
        System.out.println("            INPUT DATA KATALOG ALAT MUSIK           ");
        System.out.println("====================================================");

        System.out.print("Mau input berapa alat musik? ");
        int jumlah = input.nextInt();
        input.nextLine();

        for (int i = 1; i <= jumlah; i++) {
            System.out.println("\n--- Data Alat Musik ke-" + i + " ---");
            System.out.println("Pilih Jenis : 1. Gitar | 2. Piano | 3. Drum");
            System.out.print("Pilihan (1-3)   : ");
            int pilihan = input.nextInt();
            input.nextLine();

            // Spasi titik dua disejajarkan
            System.out.print("Nama Alat Musik : ");
            String nama = input.nextLine();
            System.out.print("Bahan           : ");
            String bahan = input.nextLine();
            System.out.print("Harga (Rp)      : ");
            int harga = input.nextInt();

            AlatMusik alat = null;

            if (pilihan == 1) {
                System.out.print("Jumlah Senar    : ");
                int senar = input.nextInt();
                input.nextLine();
                alat = new Gitar(nama, bahan, harga, senar);
            } else if (pilihan == 2) {
                System.out.print("Jumlah Tuts     : ");
                int tuts = input.nextInt();
                input.nextLine();
                alat = new Piano(nama, bahan, harga, tuts);
            } else if (pilihan == 3) {
                input.nextLine();
                System.out.print("Jenis Stik      : ");
                String stik = input.nextLine();
                alat = new Drum(nama, bahan, harga, stik);
            } else if (pilihan == 4) {
                System.out.println("Pilihan tidak valid!");
                input.nextLine();
                continue;
            }

            // Gabungkan hasil tiap alat musik ke variabel penampung
            hasilKatalog += alat.getInfoLengkap() + "\n";
            hasilKatalog += "----------------------------------------------------\n";
        }

        // Cetak seluruh daftar katalog sekaligus di bagian paling bawah
        System.out.println("\n====================================================");
        System.out.println("              DAFTAR KATALOG ALAT MUSIK             ");
        System.out.println("====================================================");
        System.out.print(hasilKatalog);
        System.out.println("====================================================");

        input.close();
    }
}